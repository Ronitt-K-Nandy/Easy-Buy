package com.substring.easybuy.apigateway.config;

import com.substring.easybuy.apigateway.filter.AuthenticationFilter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.filter.ratelimit.KeyResolver;
import org.springframework.cloud.gateway.filter.ratelimit.RateLimiter;
import org.springframework.cloud.gateway.filter.ratelimit.RedisRateLimiter;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpMethod;
import reactor.core.publisher.Mono;

import java.time.Duration;

@Configuration
public class RouteConfig {


    private final String productServiceId;
    private final String cartOrderServiceId;
    private final String usersServiceId;
    private final String inventoryServiceId;
    private KeyResolver keyResolver;
    private RedisRateLimiter redisRateLimiter;
    private final AuthenticationFilter authenticationFilter;

    public RouteConfig(@Value("${PRODUCT_APPLICATION_NAME}") String productServiceId,
                       @Value("${CART_ORDER_APPLICATION_NAME}") String cartOrderServiceId,
                       @Value("${USER_APPLICATION_NAME}") String usersServiceId,
                       @Value("${INVENTORY_APPLICATION_NAME}") String inventoryServiceId,
                       AuthenticationFilter authenticationFilter) {
        this.productServiceId = productServiceId;
        this.cartOrderServiceId = cartOrderServiceId;
        this.usersServiceId = usersServiceId;
        this.inventoryServiceId = inventoryServiceId;
        this.authenticationFilter = authenticationFilter;
    }

    @Bean
    public RouteLocator route(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("product-route", route -> route
                        .path("/products", "/products/**")
                        .filters(f -> f.filter(authenticationFilter.apply(new AuthenticationFilter.Config()))
                                .addRequestHeader("x-api-gateway", "value from api gateway")
                                //while testing add "user" in key and a random value in "Value" under Headers in Postman
                                .requestRateLimiter(rateLimitConfig -> rateLimitConfig.setKeyResolver(keyResolver).setRateLimiter(redisRateLimiter))
                                .circuitBreaker(c -> c.setName("productCircuitBreaker")
                                        .setFallbackUri("forward:/product-fallback"))
                                .rewritePath("^/products$", "/api/products")
                                .rewritePath("^/products/(?<remaining>.*)", "/api/products/${remaining}"))
                        .uri("lb://"+productServiceId))
                .route("cart-order-route", route -> route
                        .path("/carts","/carts/**")
                        .filters(f -> f.filter(authenticationFilter.apply(new AuthenticationFilter.Config()))
                                .rewritePath("^/carts$", "/api/carts")
                                .rewritePath("^/carts/(?<remaining>.*)", "/api/carts/${remaining}")
                                .retry(retryConfig -> retryConfig.setRetries(3)
                                        .setMethods(HttpMethod.GET, HttpMethod.POST)
                                        .setBackoff(Duration.ofMillis(100), Duration.ofMillis(1000), 2, true)))
                        .uri("lb://"+cartOrderServiceId))
                .route("users-route", route -> route.path("/users/**").filters(f ->
                        f.filter(authenticationFilter.apply(new AuthenticationFilter.Config()))
                                .rewritePath("/users/?(?<remaining>.*)", "/${remaining}")
                ).uri("lb://" + usersServiceId))
                .route("inventory-route", route -> route
                        .path("/inventories","/inventories/**")
                        .filters(f -> f.filter(authenticationFilter.apply(new AuthenticationFilter.Config()))
                                .rewritePath("^/inventories$", "/api/inventories")
                                .rewritePath("^/inventories/(?<remaining>.*)", "/api/inventories/${remaining}")
                                .retry(retryConfig -> retryConfig.setRetries(3)
                                        .setMethods(HttpMethod.GET, HttpMethod.POST)
                                        .setBackoff(
                                                Duration.ofMillis(100),
                                                Duration.ofMillis(1000),
                                                2,
                                                true
                                        )
                                )
                        )
                        .uri("lb://"+inventoryServiceId))
                .build();
    }

}

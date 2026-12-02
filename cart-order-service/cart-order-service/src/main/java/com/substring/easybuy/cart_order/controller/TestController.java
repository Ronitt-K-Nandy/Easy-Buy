package com.substring.easybuy.cart_order.controller;

import com.substring.easybuy.cart_order.client.ProductClientTest;
import com.substring.easybuy.cart_order.dto.PagedResponse;
import com.substring.easybuy.cart_order.dto.ProductResponse;
import com.substring.easybuy.cart_order.dto.ProductSnapshot;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@Validated
@RequestMapping("cart0rder/api/test")
@Slf4j
public class TestController {

	@Autowired
	private ProductClientTest _productClientTest;

	@Autowired
	private RestTemplate restTemplate;


	@Retry(name = "testFeignClientRY", fallbackMethod = "testFeignClient")
	@RateLimiter(name = "testFeignClientRL")
	@CircuitBreaker(name = "testFeignClientCB")
	@GetMapping("/{productId}")
	public ProductResponse testFeignClient(@PathVariable String productId)
	{
		System.out.println("Entering teswt Feign Client");
		return _productClientTest.getProductById(productId);
	}

	public ProductResponse testFeignClient(String id, Throwable exception) {
		System.out.println("All resilience attempts exhausted: " + exception.getMessage());
		return new ProductResponse();
	}


	@GetMapping("/products")
	public PagedResponse<ProductResponse> testFeignClient2()
	{
		return _productClientTest.getProducts();
	}

	@GetMapping("/client/{productId}")
	public ResponseEntity<ProductSnapshot> getProductForProductClient(@PathVariable("productId") String productId){
		ResponseEntity<ProductSnapshot> forEntity = restTemplate.getForEntity("http://PRODUCT-SERVICE/api/products/" + productId, ProductSnapshot.class);
		return forEntity;
	}

	@GetMapping("/retry/client/{productId}")
	@Retry(name="getProductForProductClientRetry", fallbackMethod = "testRetryForRestClientOrTemplateFallBack")
	public ResponseEntity<ProductSnapshot> testRetryForRestClientOrTemplate(@PathVariable("productId") String productId){
		log.info("Retrying...");
		if(true){
			throw new NullPointerException();
		}
		ResponseEntity<ProductSnapshot> forEntity = restTemplate.getForEntity("http://PRODUCT-SERVICE/api/products/" + productId, ProductSnapshot.class);
		return forEntity;
	}

	public ResponseEntity<ProductSnapshot> testRetryForRestClientOrTemplateFallBack(@PathVariable("productId") String productId, Throwable t){
		log.info("Retry Fallabck ..."+t.getMessage());
		return null;
	}

	@GetMapping("/retry/named/client/{productId}")
	@Retry(name="getProductForProductClientRetryNamed", fallbackMethod = "testRetryForRestClientOrTemplateFallBackNamed")
	public ResponseEntity<ProductSnapshot> testRetryForRestClientOrTemplateNamed(@PathVariable("productId") String productId){
		log.info("Retrying...");
		if(true){
			throw new NullPointerException();
		}
		ResponseEntity<ProductSnapshot> forEntity = restTemplate.getForEntity("http://PRODUCT-SERVICE/api/products/" + productId, ProductSnapshot.class);
		return forEntity;
	}

	public ResponseEntity<ProductSnapshot> testRetryForRestClientOrTemplateFallBackNamed(@PathVariable("productId") String productId, Throwable t){
		log.info("Retry Fallabck ..."+t.getMessage());
		return null;
	}

	@GetMapping("/cb/client/{productId}")
	@CircuitBreaker(name="getProductForProductClientCB", fallbackMethod ="fallBackForCBClientAndTemplate")
	public ResponseEntity<?> testCBForRestClientOrTemplate(@PathVariable("productId") String productId){
		ResponseEntity<ProductSnapshot> forEntity = restTemplate.getForEntity("http://PRODUCT-SERVICE/api/products/" + productId, ProductSnapshot.class);
		return forEntity;
	}

	public ResponseEntity<?> fallBackForCBClientAndTemplate(String productId, Exception ex){
		return ResponseEntity
				.status(HttpStatus.SERVICE_UNAVAILABLE)
				.body("Server is down, please after sometime...");
	}

	@GetMapping("/cb/named/client/{productId}")
	@CircuitBreaker(name="getProductForProductClientCBNamed", fallbackMethod ="fallBackForCBClientAndTemplateNamed")
	public ResponseEntity<?> testCBForRestClientOrTemplateNamed(@PathVariable("productId") String productId){
		ResponseEntity<ProductSnapshot> forEntity = restTemplate.getForEntity("http://PRODUCT-SERVICE/api/products/" + productId, ProductSnapshot.class);
		return forEntity;
	}

	public ResponseEntity<?> fallBackForCBClientAndTemplateNamed(String productId, Exception ex){
		return ResponseEntity
				.status(HttpStatus.SERVICE_UNAVAILABLE)
				.body("Server is down, please after sometime...");
	}

	@GetMapping("/rl/client/{productId}")
	@RateLimiter(name="getProductForProductClientRL", fallbackMethod ="fallBackForRateLimiterClientAndTemplate")
	public ResponseEntity<?> testRateLimiterForRestClientOrTemplate(@PathVariable("productId") String productId){
		ResponseEntity<ProductSnapshot> forEntity = restTemplate.getForEntity("http://PRODUCT-SERVICE/api/products/" + productId, ProductSnapshot.class);
		return forEntity;
	}

	public ResponseEntity<?> fallBackForRateLimiterClientAndTemplate(String productId,Throwable t){
		return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
				.body("Too Many Requests hitting the server...Try after sometime...");
	}

	@GetMapping("/rl/default/client/{productId}")
	@RateLimiter(name="getProductForProductClientDefault", fallbackMethod ="fallBackForRateLimiterClientAndTemplateDefault")
	public ResponseEntity<?> testRateLimiterForRestClientOrTemplateDefault(@PathVariable("productId") String productId){
		ResponseEntity<ProductSnapshot> forEntity = restTemplate.getForEntity("http://PRODUCT-SERVICE/api/products/" + productId, ProductSnapshot.class);
		return forEntity;
	}

	public ResponseEntity<?> fallBackForRateLimiterClientAndTemplateDefault(String productId,Throwable t){
		return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
				.body("Too Many Requests hitting the server...Try after sometime...");
	}
}

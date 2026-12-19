package com.substring.easybuy.products;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.bus.jackson.RemoteApplicationEventScan;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import java.util.TimeZone;

@EnableJpaAuditing
@SpringBootApplication
@RemoteApplicationEventScan(basePackages = "com.substring.easybuy.common.events") //@RemoteApplicationEventScan(basePackages = {"com.acme", "foo.bar", "fizz.buzz"})
public class ProductsServiceApplication {

	public static void main(String[] args) {
		System.out.println("JVM Timezone:"+TimeZone.getDefault());
		TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
		SpringApplication.run(ProductsServiceApplication.class, args);
	}

}

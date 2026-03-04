package com.springcart.ecommerce;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class SpringcartBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringcartBackendApplication.class, args);
    }
}

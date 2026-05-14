package com.example.redis.cache.implementation;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class RedisCacheImplementationInSpringBootApplication {

	public static void main(String[] args) {
		SpringApplication.run(RedisCacheImplementationInSpringBootApplication.class, args);
	}

}

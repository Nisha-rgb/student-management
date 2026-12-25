package com.MsApp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class MsAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(MsAppApplication.class, args);
	}

}

package com.lipms.lipms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class LipmsApplication {

	public static void main(String[] args) {
		SpringApplication.run(LipmsApplication.class, args);
		System.out.println("LIPMS Application Started Successfully..");
	}

}

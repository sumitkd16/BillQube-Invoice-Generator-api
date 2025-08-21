package com.skd.invoicegenapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.config.EnableMongoAuditing;

@SpringBootApplication
@EnableMongoAuditing
public class InvoicegenapiApplication {

	public static void main(String[] args) {
		SpringApplication.run(InvoicegenapiApplication.class, args);
	}

}

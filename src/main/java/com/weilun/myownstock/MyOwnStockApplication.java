package com.weilun.myownstock;

import com.weilun.myownstock.storage.StorageController;
import com.weilun.myownstock.storage.StorageRepo;
import com.weilun.myownstock.storage.StorageService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@ConfigurationPropertiesScan
public class MyOwnStockApplication {

	public static void main(String[] args) {
		SpringApplication.run(MyOwnStockApplication.class, args);
	}

}

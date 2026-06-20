package com.inventory.smart;

import com.inventory.smart.config.StockConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@EnableConfigurationProperties(StockConfig.class)
@SpringBootApplication
public class SmartInventoryApplication {

	public static void main(String[] args) {
		SpringApplication.run(SmartInventoryApplication.class, args);
	}

}

package com.inventory.smart.config; 

import org.springframework.boot.context.properties.ConfigurationProperties;
import com.inventory.smart.config.StockConfig;

@ConfigurationProperties(prefix = "inventario.stock")
public record StockConfig(int minimo, int critico) {}

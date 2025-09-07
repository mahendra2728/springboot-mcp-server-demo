package com.pm.mcp;

import com.pm.mcp.service.ProductService;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringbootMcpServerDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringbootMcpServerDemoApplication.class, args);
	}

	@Bean
	public ToolCallbackProvider productsTools(ProductService productService) {
		return MethodToolCallbackProvider.builder().toolObjects(productService).build();
	}

}

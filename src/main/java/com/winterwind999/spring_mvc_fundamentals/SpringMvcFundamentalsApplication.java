package com.winterwind999.spring_mvc_fundamentals;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.tomcat.servlet.TomcatServletWebServerFactory;
import org.springframework.boot.web.server.WebServerFactoryCustomizer;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringMvcFundamentalsApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringMvcFundamentalsApplication.class, args);
	}

	@Bean
	public WebServerFactoryCustomizer<TomcatServletWebServerFactory> webServerFactoryCustomizer() {
		return factory -> factory.setDocumentRoot(new java.io.File("src/webapp"));
	}
}

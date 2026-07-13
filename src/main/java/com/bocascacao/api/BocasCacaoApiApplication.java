package com.bocascacao.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "com.bocascacao")
@EntityScan(basePackages = "com.bocascacao.model")
@EnableJpaRepositories(basePackages = "com.bocascacao.repository")
public class BocasCacaoApiApplication {
    public static void main(String[] args) {
        SpringApplication.run(BocasCacaoApiApplication.class, args);
    }
}

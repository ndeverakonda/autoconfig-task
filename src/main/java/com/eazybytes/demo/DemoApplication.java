package com.eazybytes.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.core.env.Environment;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Bean
    public CommandLineRunner runner(ApplicationContext context, Environment env) {
        return args -> {

            System.out.println("\n--- ACTIVE PROFILES ---");
            for (String profile : env.getActiveProfiles()) {
                System.out.println(profile);
            }

            System.out.println("\n--- SAMPLE PROPERTIES ---");
            System.out.println("spring.datasource.type = " + env.getProperty("spring.datasource.type"));
            System.out.println("server.port = " + env.getProperty("server.port"));

            System.out.println("\n--- BEANS IN CONTEXT ---");
            String[] beans = context.getBeanDefinitionNames();
            for (String bean : beans) {
                System.out.println(bean);
            }
        };
    }
}
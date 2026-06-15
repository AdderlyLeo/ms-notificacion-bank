package org.msvc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"org.msvc", "org.gateway"})
public class Main {
    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }
}
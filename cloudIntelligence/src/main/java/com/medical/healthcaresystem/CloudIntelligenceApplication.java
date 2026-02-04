package com.medical.healthcaresystem;   // ✅ CHANGE THIS

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.medical.healthcaresystem")
public class CloudIntelligenceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CloudIntelligenceApplication.class, args);
    }
}

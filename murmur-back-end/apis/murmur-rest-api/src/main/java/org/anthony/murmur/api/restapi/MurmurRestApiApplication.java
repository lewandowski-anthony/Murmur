package org.anthony.murmur.api.restapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "org.anthony.murmur")
public class MurmurRestApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(MurmurRestApiApplication.class, args);
    }
}

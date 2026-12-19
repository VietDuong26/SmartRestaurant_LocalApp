package com.example.localsmartrestaurant;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.concurrent.CountDownLatch;

@SpringBootApplication

public class LocalSmartRestaurantApplication {

    public static void main(String[] args) throws InterruptedException {
        Path file = Paths.get(System.getenv("APPDATA"),
                "SmartRestaurant",
                "application.properties");
        if(Files.exists(file)){
            System.setProperty("spring.config.location", "file:" + file.toAbsolutePath());
        }else{
            System.setProperty("spring.config.location", "classpath:/application.properties");
        }
        SpringApplication.run(LocalSmartRestaurantApplication.class, args);
        CountDownLatch latch = new CountDownLatch(1);
        latch.await();
    }

}

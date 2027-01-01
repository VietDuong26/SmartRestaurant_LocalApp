package com.example.localsmartrestaurant.config;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Slf4j
@Configuration
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class InitConfig {

    HostStompSessionHandler handler;

    @Bean
    int init() {
        try {
            handler.connect();
            log.info("Init finished!");
            return 1;
        } catch (Exception e) {
            log.error("Init failed!", e);
            return 0;
        }
    }
}

package com.example.FeignClient_OrderService.client;

import feign.Logger;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FeignConfig {

    @Bean
    public Logger.Level feignLoggerLevel1(){
        return  Logger.Level.FULL;
    }
}

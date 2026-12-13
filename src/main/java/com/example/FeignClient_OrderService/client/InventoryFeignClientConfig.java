package com.example.FeignClient_OrderService.client;

import feign.Logger;
import feign.Request;
import feign.Retryer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;

@Configuration
public class InventoryFeignClientConfig {

    @Bean
    public Logger.Level feignLoggerLevel(){
        return  Logger.Level.BASIC;
    }

//    //TODO Timedout
//    @Bean
//    public Request.Options getOptions(){
//        return  new Request.Options(Duration.ofMillis(5000),Duration.ofMillis(8000), true);
//    }
//
//    @Bean
//    public Retryer retryer(){
//        return  new Retryer.Default(1L, 2L, 3);
//    }

}

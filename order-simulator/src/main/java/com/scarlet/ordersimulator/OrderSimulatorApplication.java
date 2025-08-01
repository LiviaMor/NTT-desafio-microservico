package com.scarlet.ordersimulator;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@EnableEurekaServer
@SpringBootApplication
public class OrderSimulatorApplication {

    public static void main(String[] args) {
        SpringApplication.run(OrderSimulatorApplication.class, args);
    }

}

package com.bl;

import com.bl.listeners.*;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;

@SpringBootApplication
public class EventListenersApplication {
    public static void main(String[] args) {
        SpringApplication springApplication = new SpringApplicationBuilder(EventListenersApplication.class)
                .listeners(new BLApplicationStartingEvent(),
                        new BLApplicationEnviornmentPreparedEvent(),
                        new BLApplicationPreparedEvent(),
                        new BLApplicationStartedEvent(),
                        new BLApplicationReadyEvent(),
                        new GlobalEvent())
                .build();

        springApplication.run(args);
        System.out.println("Application is running...");
    }
}

package com.bl.listeners;

import com.bl.beans.Toy;
import org.springframework.boot.context.event.ApplicationStartedEvent;
import org.springframework.context.ApplicationListener;

public class BLApplicationStartedEvent implements ApplicationListener<ApplicationStartedEvent> {
    @Override
    public void onApplicationEvent(ApplicationStartedEvent event) {
        System.out.println("Application Started Event");
        Toy toy = event.getApplicationContext().getBean("toy",Toy.class);

    }
}

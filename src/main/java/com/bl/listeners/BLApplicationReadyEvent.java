package com.bl.listeners;

import com.bl.beans.Toy;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationListener;

public class BLApplicationReadyEvent implements ApplicationListener<ApplicationReadyEvent> {
    @Override
    public void onApplicationEvent(ApplicationReadyEvent event) {
        System.out.println("Application ready to use:"+" "+event.getClass().getName());
        Toy toy = event.getApplicationContext().getBean("toy",Toy.class);
        toy.play();

    }
}

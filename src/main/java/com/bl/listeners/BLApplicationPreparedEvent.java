package com.bl.listeners;

import com.bl.beans.Toy;
import org.springframework.boot.context.event.ApplicationPreparedEvent;
import org.springframework.context.ApplicationListener;

public class BLApplicationPreparedEvent implements ApplicationListener<ApplicationPreparedEvent> {
    @Override
    public void onApplicationEvent(ApplicationPreparedEvent event) {
        System.out.println("Application Prepared Event:"+" "+event.getApplicationContext().getClass().getName());
    }
}

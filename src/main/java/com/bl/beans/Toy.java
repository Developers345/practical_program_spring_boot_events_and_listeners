package com.bl.beans;

import org.springframework.stereotype.Component;

@Component
public class Toy {

    public Toy()
    {
        System.out.println("toy is initializing..");
    }

    public void play()
    {
        System.out.println("Playing.....");
    }

}

package org.example;

import jdk.jfr.DataAmount;
import lombok.Data;

@Data
public class Bike {
    public void run(){
        System.out.println("Started");
    }

}

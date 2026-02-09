package com.example.demo_spring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Dev {

//    @Autowired   // Field Injection
//    private Laptop laptop;
    @Autowired
    @Qualifier("laptop")
    private Computer comp;
//  Constructor Injection
//    public Dev(Laptop laptop) {
//        this.laptop = laptop;
//    }

//    @Autowired    // Setter Injection
//    public void setLaptop(Laptop laptop) {
//        this.laptop = laptop;
//    }

    public void build() {
//        laptop.compile();
//        laptop.debug();
        comp.compile();
        comp.debug();
        System.out.println("Working on the awesome project!!");
    }
}

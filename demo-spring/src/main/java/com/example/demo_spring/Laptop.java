package com.example.demo_spring;

import org.springframework.stereotype.Component;

@Component
public class Laptop implements Computer {

    public  void compile() {
        System.out.println("Compiling with 404 bugs");
    }

    public  void debug() {
        System.out.println("debugging is Start");
    }
}

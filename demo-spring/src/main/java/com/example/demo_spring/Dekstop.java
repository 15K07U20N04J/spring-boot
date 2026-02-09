package com.example.demo_spring;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
//@Primary
public class Dekstop implements Computer {

    public  void compile() {
        System.out.println("Compiling with 404 bugs but faster");
    }

    public  void debug() {
        System.out.println("debugging is Start but faster");
    }
}

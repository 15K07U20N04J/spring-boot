package org.example;

public class Dev {

    private Computer comp;
    private int age;

    public  Dev() {
        System.out.println("Dev Constructor");
    }

//    public  Dev(int age) {
//        this.age = age;
//        System.out.println("Dev Constructor Para");
//    }

//    public  Dev(Laptop laptop) {
//        this.laptop = laptop;
//        System.out.println("Dev Constructor Para");
//    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

//    public Laptop getLaptop() {
//        return laptop;
//    }
//
//    public void setLaptop(Laptop laptop) {
//        this.laptop = laptop;
//    }


    public Computer getComp() {
        return comp;
    }

    public void setComp(Computer comp) {
        this.comp = comp;
    }

    public void build() {
//        laptop.compile();
        comp.compile();
        System.out.println("Working on the Awesome project!!");
    }
}


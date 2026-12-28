package org.selfpractice.demo.com.bank;

class Device {
    String brand;

    Device(String brand) {
        this.brand = brand;
        System.out.println("Device: " + brand);
    }
}

class Laptop extends Device {
    Laptop() {
        super("Asus");
        System.out.println("Laptop Ready");
    }
}

public class Test3 {
    public static void main(String[] args) {
        Laptop l = new Laptop();
    }
}
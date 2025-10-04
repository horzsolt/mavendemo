package com.example.cart;

public class ApplicationStarter {
    public static void main(String[] args) throws Exception {
        // Load Product and Apple reflectively
        Class<?> appleClass = Class.forName("com.example.product.Apple");
        Object apple = appleClass.getDeclaredConstructor().newInstance();

        System.out.println("Created product: " + apple);
    }
}


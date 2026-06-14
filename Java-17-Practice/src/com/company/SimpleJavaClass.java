package com.company;

public class SimpleJavaClass {
    public static void main(String[] args) {
        ThreadLocal<Integer> id = new ThreadLocal<>();
        System.out.println("Main");
    }
}

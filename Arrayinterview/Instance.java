package com.Arrayinterview;

class Animal { }
class Dog extends Animal { }

public class Instance {
    public static void main(String[] args) {

        Animal a = new Dog();

        System.out.println(a instanceof Animal); // true
        System.out.println(a instanceof Dog);    // true
    }
}

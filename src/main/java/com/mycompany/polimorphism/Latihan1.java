/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.polimorphism;

import java.util.*;

class Animal {
    void speak() {
        System.out.println("Hewan berbicara...");
    }
}

class Dog extends Animal {
    @Override
    void speak() {
        System.out.println("Anjing: Guk guk!");
    }

    void fetch() {
        System.out.println("Anjing sedang mengambil tongkat!");
    }
}

class Bird extends Animal {
    @Override
    void speak() {
        System.out.println("Burung: Cuit cuit!");
    }
}

public class Latihan1 {
    public static void main(String[] args) {

        List<Animal> animals = new ArrayList<>();
        animals.add(new Dog());
        animals.add(new Bird());
        animals.add(new Dog());

        for (Animal a : animals) {
            a.speak();

            if (a instanceof Dog) {
                ((Dog) a).fetch();
            }
        }
    }
}


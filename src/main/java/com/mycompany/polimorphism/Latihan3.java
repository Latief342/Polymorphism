/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.polimorphism;

import java.util.*;

interface Payable {
    double pay();
}

class Employee implements Payable {
    double salary;

    Employee(double salary) {
        this.salary = salary;
    }

    @Override
    public double pay() {
        return salary;
    }
}

class Contractor implements Payable {
    double hourlyRate;
    int hours;

    Contractor(double hourlyRate, int hours) {
        this.hourlyRate = hourlyRate;
        this.hours = hours;
    }

    @Override
    public double pay() {
        return hourlyRate * hours;
    }
}

public class Latihan3 {
    public static void main(String[] args) {
        List<Payable> payables = new ArrayList<>();

        payables.add(new Employee(5_000_000));
        payables.add(new Contractor(100_000, 40));

        double totalPay = 0;
        for (Payable p : payables) {
            totalPay += p.pay();
        }

        System.out.println("Total pembayaran kepada semua pekerja: " + totalPay);
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.polimorphism;

class Base {
    void f(Number n) {
        System.out.println("Base.f(Number) dipanggil");
    }
}

class Sub extends Base {
    // Ini bukan override, tetapi overload
    void f(Integer i) {
        System.out.println("Sub.f(Integer) dipanggil");
    }
}

public class Latihan4 {
    public static void main(String[] args) {
        Base b = new Sub();

        b.f(10);  
        // Output yang muncul:
        // "Base.f(Number) dipanggil"
        //
        // Mengapa?
        // Karena pemilihan method dilakukan berdasarkan
        // TIPE REFERENSI (Base), bukan objek aslinya.
        // Base hanya memiliki f(Number), sehingga itu yang dipanggil.
    }
}

package com.cars;

public class Test {

    public static void main(String[] args) {

        Voiture v1 = new Voiture("Toyota", "Corolla", 2022);

        v1.afficherDetail();

        v1.accelerer();
        v1.accelerer();
        v1.freiner();

        System.out.println("----- Après modification -----");

        v1.afficherDetail();
    }
}
package com.example;

public class Main {

    public static void main(String[] args) {

        // EJERCICIO 1
        System.out.println("=== EJERCICIO 1 ===");

        Libro l1 = new Libro();
        l1.mostrarDetalles();

        System.out.println();

        Libro l2 = new Libro("Harry Potter", "J.K. Rowling");
        l2.mostrarDetalles();

        System.out.println();

        Libro l3 = new Libro("El Señor de los Anillos", "J.R.R. Tolkien", 1200);
        l3.mostrarDetalles();

        // EJERCICIO 2
        System.out.println("\n=== EJERCICIO 2 ===");

        CuentaBancaria cuenta = new CuentaBancaria("Maria", 500);

        cuenta.depositar(200);

        System.out.println("Saldo: " + cuenta.getSaldo());

        cuenta.retirar(1000);

        System.out.println("Saldo final: " + cuenta.getSaldo());

        // EJERCICIO 3
        System.out.println("\n=== EJERCICIO 3 ===");

        Estudiante e = new Estudiante("Pedro", 21, 2.5);

        e.mostrarInfo();
    }
}
package com.example;

public class CuentaBancaria {
    private String titular;
    private double saldo;

    // Constructor
    public CuentaBancaria(String titular, double saldoInicial) {
        this.titular = titular;

        if (saldoInicial < 0) {
            this.saldo = 0;
        } else {
            this.saldo = saldoInicial;
        }
    }

    // Getter titular
    public String getTitular() {
        return titular;
    }

    // Setter titular
    public void setTitular(String titular) {
        this.titular = titular;
    }

    // Getter saldo
    public double getSaldo() {
        return saldo;
    }

    // Depositar dinero
    public void depositar(double cantidad) {
        if (cantidad > 0) {
            saldo += cantidad;
        } else {
            System.out.println("La cantidad a depositar debe ser mayor que 0 ");
        }
    }

    // Retirar dinero
    public void retirar(double cantidad) {
        if (cantidad <= 0) {
            System.out.println("La cantidad a retirar debe ser mayor que 0 ");
        } else if (cantidad > saldo) {
            System.out.println("Error: fondos insuficientes");
        } else {
            saldo -= cantidad;
        }
    }
}

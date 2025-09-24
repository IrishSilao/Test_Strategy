/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.teststrategy;

public class Mobile implements Payment {
      private String number;
    private int pin;

    public Mobile(String number, int pin) {
        this.number = number;
        this.pin = pin;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Paid using mobile wallet: " + amount);
    }
}

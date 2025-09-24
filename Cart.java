/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.teststrategy;

public class Cart {
     private double amount;
    
    public Cart(double amount) {
        this.amount = amount;
    }
    
    public void pay(Payment mode) {
        mode.pay(amount);
    }
}

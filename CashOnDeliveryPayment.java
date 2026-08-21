/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication57;

/**
 *
 * @author AHMAD
 */
public class CashOnDeliveryPayment implements PaymentStrategy {

    @Override
    public void pay(double amount) {

        System.out.println(
                "[CashOnDeliveryPayment]: $"
                + amount
                + " will be paid on delivery"
        );

    }
}

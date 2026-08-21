/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication57;

/**
 *
 * @author AHMAD
 */
public class ShoppingCart {

    private final PaymentStrategy paymentStrategy;

    public ShoppingCart(PaymentStrategy paymentStrategy) {

        this.paymentStrategy = paymentStrategy;

    }

    public void checkout(Item item) {

        System.out.println(
                "Item: " + item.getName()
        );

        System.out.println(
                "Total: $" + item.getPrice()
        );

        paymentStrategy.pay(item.getPrice());

    }
}

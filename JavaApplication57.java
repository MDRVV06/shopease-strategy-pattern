/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication57;

/**
 *
 * @author
 */
public class JavaApplication57 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Item item1 = new Item("Headphones", 50.0);

        PaymentStrategy payment = (PaymentStrategy) new CreditCardPayment();

        ShoppingCart cart = new ShoppingCart(payment);

        cart.checkout(item1);

        System.out.println();

        Item item2 = new Item("Keyboard", 75.0);

        payment = new PayPalPayment();

        cart = new ShoppingCart(payment);

        cart.checkout(item2);

        System.out.println();

        Item item3 = new Item("Mouse", 25.0);

        payment = new CryptoWalletPayment();

        cart = new ShoppingCart(payment);

        cart.checkout(item3);

        System.out.println();

        Item item4 = new Item("Laptop Stand", 40.0);

        payment = new CashOnDeliveryPayment();

        cart = new ShoppingCart(payment);

        cart.checkout(item4);

    }
}

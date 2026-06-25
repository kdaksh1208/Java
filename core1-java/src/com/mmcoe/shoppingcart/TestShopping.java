package com.mmcoe.shoppingcart;


public class TestShopping {

    public static void main(String[] args) {

        ShoppingCart cart = new ShoppingCart();

        try {

            cart.addToCart(new Product("Marker", 25));
            cart.addToCart(new Product("Duster", 75));

            // Testing exception
            cart.addToCart(null);

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

        }

        cart.checkout();
    }
}
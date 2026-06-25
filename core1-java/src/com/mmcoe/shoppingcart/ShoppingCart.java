package com.mmcoe.shoppingcart;

public class ShoppingCart {

    private Product[] items;
    private double total;
    private int idx;

    public ShoppingCart() {
        items = new Product[5];
        total = 0;
        idx = 0;
    }

    public void addToCart(Product p) throws ShoppingCartException {

        if (idx == items.length) {
            throw new ShoppingCartException("Cart is full!");
        }

        items[idx++] = p;
        total += p.getPrice();
    }

    public void checkout() throws ShoppingCartException {

        System.out.println("Items in Cart:");

        for (int i = 0; i < idx; i++) {
            System.out.println(items[i]);
        }

        System.out.println("Total Amount = " + total);
    }
}
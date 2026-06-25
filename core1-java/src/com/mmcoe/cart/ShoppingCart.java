package com.mmcoe.cart;

import com.mmcoe.ds.LinkedList;

public class ShoppingCart implements Shopping {

    private LinkedList<Product> items;
    private double total;

    public ShoppingCart() {
        items = new LinkedList<Product>();
        total = 0;
    }

    @Override
    public void addToCart(Product p) throws ShoppingCartException {

        if (items.size() == 5) {
            throw new ShoppingCartException("Cart is full!");
        }

        items.add(p);
        total += p.getPrice();
    }

    @Override
    public void checkout() throws ShoppingCartException {

        if (items.size() == 0) {
            throw new ShoppingCartException("Cart is empty!");
        }

        System.out.println("Items in Cart:");

        for (int i = 0; i < items.size(); i++) {
            System.out.println(items.get(i));
        }

        System.out.println("Total Amount = " + total);
    }
}
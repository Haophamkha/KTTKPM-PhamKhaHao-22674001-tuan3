package org.example.Bai1.Task_ObserverPattern;

public class Main {
    public static void main(String[] args) {
        Stock stock = new Stock("AAPL");

        Observer inv1 = new Investor("Alice");
        Observer inv2 = new Investor("Bob");

        stock.attach(inv1);
        stock.attach(inv2);

        stock.setPrice(150.0);
        stock.setPrice(180.0);
    }
}
package org.example.Bai1.Task_ObserverPattern;

class Stock extends Subject {
    private String name;
    private double price;

    public Stock(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
        notifyObservers("Stock " + name + " new price: " + price);
    }
}

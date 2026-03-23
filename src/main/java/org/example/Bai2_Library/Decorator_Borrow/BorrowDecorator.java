package org.example.Bai2_Library.Decorator_Borrow;

public abstract class BorrowDecorator implements Borrow {
    protected Borrow wrappee;

    public BorrowDecorator(Borrow b) {
        this.wrappee = b;
    }
}

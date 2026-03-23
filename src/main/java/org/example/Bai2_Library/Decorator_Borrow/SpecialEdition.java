package org.example.Bai2_Library.Decorator_Borrow;

public class SpecialEdition extends BorrowDecorator {
    public SpecialEdition(Borrow b) { super(b); }

    public String borrow() {
        return wrappee.borrow() + " + Special Edition";
    }
}
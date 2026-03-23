package org.example.Bai2_Library.Decorator_Borrow;

public class ExtendTime extends BorrowDecorator {
    public ExtendTime(Borrow b) { super(b); }

    public String borrow() {
        return wrappee.borrow() + " + Extend Time";
    }
}

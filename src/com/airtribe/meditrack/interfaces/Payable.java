package com.airtribe.meditrack.interfaces;

public interface Payable {
    double calculateTotal();

    default void printReceiptHeader() {
        System.out.println("====== MEDITRACK OFFICIAL RECEIPT ======");
    }
}

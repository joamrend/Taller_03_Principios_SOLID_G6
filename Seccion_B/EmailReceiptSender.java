package com.joamrend.java_practice;

public class EmailReceiptSender implements ReceiptSender {
    @Override
    public void sendReceipt(double total) {
        System.out.println("Sending receipt by email... Total: $" + total);
    }
}
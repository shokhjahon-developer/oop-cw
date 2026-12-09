package com.hoodieshop;

public interface PaymentMethod {

    String getName();

    boolean pay(double amount);
}

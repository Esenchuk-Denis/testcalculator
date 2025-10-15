package com.example.testcalculator.exceptions;

public class DivideByZero extends IllegalArgumentException {

    public DivideByZero() {
        super("Деление на ноль");

    }
}

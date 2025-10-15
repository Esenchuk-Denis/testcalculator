package com.example.testcalculator.service;

import com.example.testcalculator.exceptions.DivideByZero;
import org.springframework.stereotype.Component;

@Component
public class ServiceImpl implements Service {

    @Override
    public String hello() {
        return "Добро пожаловать в калькулятор";
    }

    @Override
    public int plus(int num1, int num2) {
        int total;
        total = num1 + num2;
        return total;
    }
    @Override
    public int minus(int num1, int num2)  {
        int total;
        total=num1-num2;
        return total;
    }
    @Override
    public int multiply(int num1, int num2) {
        int total;
        total=num1*num2;
        return total;
    }

    @Override
    public int divide(int num1, int num2) {
        int total;
        if (num2 == 0) {
           throw new DivideByZero();
        }
        total=num1/num2;
        return total;
    }
}

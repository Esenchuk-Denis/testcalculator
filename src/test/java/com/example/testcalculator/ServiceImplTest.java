package com.example.testcalculator;

import com.example.testcalculator.exceptions.DivideByZero;
import com.example.testcalculator.service.ServiceImpl;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ServiceImplTest {
    private final ServiceImpl out = new ServiceImpl();

    @Test
    public void shouldReturn3WhenPlus2And1(){
        assertEquals(3, out.plus(2, 1));}
    @Test
    public void shouldReturn10WhenPlus5And5(){
        assertEquals(10, out.plus(5, 5));}

    @Test
    public void shouldReturn5WhenMinus7And2(){
        assertEquals(5, out.minus(7, 2));}
    @Test
    public void shouldReturn3WhenMinus5And2(){
        assertEquals(3, out.minus(5, 2));}

    @Test
    public void shouldReturn4WhenMultiply2And2(){
        assertEquals(4, out.multiply(2, 2));}
    @Test
    public void shouldReturn6WhenMultiply3And2(){
        assertEquals(6, out.multiply(3, 2));}

    @Test
    public void shouldReturn3WhenDivide6And2(){
        assertEquals(3, out.divide(6, 2));}
    @Test
    public void shouldReturn3WhenDivide9And3(){
        assertEquals(3, out.divide(9, 3));}

    @Test
    public void shouldThrowDivideByZeroExceptionWhenDivideNum1And0() {
        assertThrows(DivideByZero.class, () -> out.divide(2, 0));
    }
}

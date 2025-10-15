package com.example.testcalculator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import com.example.testcalculator.service.ServiceImpl;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

public class ServiceImplParamTest {
    private final ServiceImpl out = new ServiceImpl();

    @MethodSource("provideArgumentsForTest")
    @ParameterizedTest
    public void shouldReturnCorrectResultPlus(int num1, int num2) {
        assertEquals(num1+num2,out.plus(num1, num2));
    }

    @MethodSource("provideArgumentsForTest")
    @ParameterizedTest
    public void shouldReturnCorrectResultMinus(int num1, int num2) {
        assertEquals(num1-num2,out.minus(num1, num2));
    }

    @MethodSource("provideArgumentsForTest")
    @ParameterizedTest
    public void shouldReturnCorrectResultMultiply(int num1, int num2) {
        assertEquals(num1*num2,out.multiply(num1, num2));
    }

    @MethodSource("provideArgumentsForTest")
    @ParameterizedTest
    public void shouldReturnCorrectResultDivide(int num1, int num2)  {
        assertEquals(num1/num2,out.divide(num1, num2));
    }


    private static Stream<Arguments> provideArgumentsForTest() {
        return Stream.of(Arguments.of(0, 2),
                Arguments.of(2, 2),
                Arguments.of(5, 6),
                Arguments.of(9, 7),
                Arguments.of(1, 1),
                Arguments.of(3, 5),
                Arguments.of(3, 1),
                Arguments.of(1, 2));
    }
}

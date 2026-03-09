package com.kovanlabs.intern.rpgbattlesystem;

import com.kovanlabs.intern.rpgbattlesystem.calculator.Calculator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertThrows;
public class CalculatorTest {
    @Test
    void divideByZeroShouldThrowException()
    {
        Calculator calculator = new Calculator();
        assertThrows(ArithmeticException.class,()->{
            calculator.divide(8,0);
        });
    }
}

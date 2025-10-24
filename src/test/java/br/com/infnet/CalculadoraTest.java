package br.com.infnet;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

public class CalculadoraTest {
    @Test
    public void testSoma() {
        Calculadora calculadora = new Calculadora();
        assertEquals(5, calculadora.soma(3, 2));
    }

    @Test
    public void testSubtracao() {
        Calculadora calculadora = new Calculadora();
        assertEquals(1, calculadora.subtracao(3, 2));
    }

    @Test
    public void testMultiplicacao() {
        Calculadora calculadora = new Calculadora();
        assertEquals(6, calculadora.multiplicacao(3, 2));
    }

    @Test
    public void testDivisao() {
        Calculadora calculadora = new Calculadora();
        assertEquals(1, calculadora.divisao(3, 2));
    }

    @Test
    public void testDivisaoErro() {
        Calculadora calculadora = new Calculadora();
        assertThrows(ArithmeticException.class, () -> calculadora.divisao(3, 0));
    }
}

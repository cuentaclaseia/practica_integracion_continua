package com.iescastelar.tests;

import com.iescastelar.Calculadora;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculadoraTest{
    final Calculadora calculadora = new Calculadora();

    @Test
    void sumarDosNumerosPositivos(){
        assertEquals(5, calculadora.sumar(2, 3));
    }
}

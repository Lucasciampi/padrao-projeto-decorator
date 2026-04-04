package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SalarioTest {

    SalarioDecoratorFactory factory;
    Salario salario;

    @BeforeEach
    void setUp() {
        factory = SalarioDecoratorFactory.getInstance();
        salario = new SalarioBase(3000f);
    }

    @Test
    void deveRetornarSalarioBase() {
        assertEquals(3000.0f, salario.calcular());
    }

    @Test
    void deveRetornarSalarioComBonus() {
        salario = factory.obterDecorador("Bonus", salario);
        assertEquals(3600.0f, salario.calcular(), 0.2);
    }

    @Test
    void deveRetornarSalarioComHoraExtra() {
        salario = factory.obterDecorador("HoraExtra", salario);
        assertEquals(3200.0f, salario.calcular(), 0.2);
    }

    @Test
    void deveRetornarSalarioComDescontoINSS() {
        salario = factory.obterDecorador("DescontoINSS", salario);
        assertEquals(2730.0f, salario.calcular());
    }

    @Test
    void deveRetornarSalarioComDescontoIR() {
        salario = factory.obterDecorador("DescontoIR", salario);
        assertEquals(2550.0f, salario.calcular());
    }

    @Test
    void deveRetornarSalarioComBonusEDescontoINSS() {
        salario = factory.obterDecorador("Bonus", salario);
        salario = factory.obterDecorador("DescontoINSS", salario);
        assertEquals(3276.0f, salario.calcular());
    }

    @Test
    void deveRetornarSalarioComTodosOsDecoradores() {
        salario = factory.obterDecorador("Bonus", salario);
        salario = factory.obterDecorador("HoraExtra", salario);
        salario = factory.obterDecorador("DescontoINSS", salario);
        salario = factory.obterDecorador("DescontoIR", salario);
        assertEquals(2939.30f, salario.calcular(), 0.01f);
    }

    @Test
    void deveLancarExcecaoParaDecoradorInexistente() {
        assertThrows(IllegalArgumentException.class, () -> {
            factory.obterDecorador("DecoradorInexistente", salario);
        });
    }

    @Test
    void deveLancarExcecaoParaDecoradorInvalido() {
        assertThrows(IllegalArgumentException.class, () -> {
            factory.obterDecorador("SalarioBase", salario);
        });
    }
}
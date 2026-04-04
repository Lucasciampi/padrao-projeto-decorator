package org.example;

public class SalarioBase implements Salario {

    private float valorBase;

    public SalarioBase() {
    }

    public SalarioBase(float valorBase) {
        this.valorBase = valorBase;
    }

    @Override
    public float calcular() {
        return this.valorBase;
    }

}
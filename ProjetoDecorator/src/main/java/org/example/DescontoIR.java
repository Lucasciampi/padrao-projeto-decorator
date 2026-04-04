package org.example;

public class DescontoIR extends SalarioDecorator {

    public DescontoIR(Salario salario) {
        super(salario);
    }

    @Override
    public float getAumento() {
        return -0.15f;
    }

}
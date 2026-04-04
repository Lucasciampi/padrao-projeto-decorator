package org.example;

public class DescontoINSS extends SalarioDecorator {

    public DescontoINSS(Salario salario) {
        super(salario);
    }

    @Override
    public float getAumento() {
        return -0.09f;
    }

}
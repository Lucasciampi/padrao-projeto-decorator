package org.example;

public class Bonus extends SalarioDecorator {

    public Bonus(Salario salario) {
        super(salario);
    }

    @Override
    public float getAumento() {
        return 0.20f;
    }

}
package org.example;

public abstract class SalarioDecorator implements Salario {

    private Salario salario;

    public SalarioDecorator(Salario salario) {
        this.salario = salario;
    }

    public Salario getSalario() {
        return salario;
    }

    public void setSalario(Salario salario) {
        this.salario = salario;
    }

    public abstract float getAumento();


    public float calcular() {
        return this.salario.calcular() * (1 + getAumento());
    }

}
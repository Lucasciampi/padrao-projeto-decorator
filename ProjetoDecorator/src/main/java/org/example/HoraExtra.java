package org.example;

public class HoraExtra extends SalarioDecorator {

    private float horasExtras;
    private float valorHora;

    public HoraExtra(Salario salario) {
        super(salario);
        this.horasExtras = 10f;
        this.valorHora = 20f;
    }

    @Override
    public float getAumento() {
        return (this.horasExtras * this.valorHora) / getSalario().calcular();
    }

}
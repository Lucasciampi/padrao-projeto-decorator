package org.example;

public class SalarioDecoratorFactory {

    private static SalarioDecoratorFactory instance;

    private SalarioDecoratorFactory() {
    }

    public static SalarioDecoratorFactory getInstance() {
        if (instance == null) {
            instance = new SalarioDecoratorFactory();
        }
        return instance;
    }

    public Salario obterDecorador( String decorador, Salario salario) {

        Class classe = null;
        Object objeto = null;

        try {
            classe = Class.forName("org.example." + decorador);
            objeto = classe.getDeclaredConstructor(Salario.class).newInstance(salario);
        } catch (Exception ex) {
            throw new IllegalArgumentException("Tipo de Decorador de Salario não encontrado.");
        }
        if (!(objeto instanceof Salario)) {
            throw new IllegalArgumentException("Decorador inválido.");
        }
        return (Salario) objeto;
    }


}

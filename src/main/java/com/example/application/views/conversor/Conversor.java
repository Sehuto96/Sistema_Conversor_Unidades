package com.example.application.views.conversor;

public abstract class Conversor implements Convertible {
    protected double valor;

    // Constructor principal
    public Conversor(double valor) {
        this.valor = valor;
    }

    // Constructor sobrecargado: acepta int
    public Conversor(int valor) {
        this.valor = (double) valor;
    }

    // Getters y setters
    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    @Override
    public abstract double convertir(String origen, String destino);

    @Override
    public abstract double convertir(String destino);

    @Override
    public abstract String getDescripcion();
}

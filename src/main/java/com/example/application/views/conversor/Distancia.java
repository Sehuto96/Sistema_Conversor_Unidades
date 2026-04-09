package com.example.application.views.conversor;

public class Distancia extends Conversor {

    // Constructor con double
    public Distancia(double valor) {
        super(valor);
    }

    // Constructor sobrecargado con int
    public Distancia(int valor) {
        super(valor);
    }

    // Convierte desde el origen especificado al destino especificado
    @Override
    public double convertir(String origen, String destino) {
        double metros = switch (origen) {
            case "km" -> valor * 1000;
            case "m"  -> valor;
            case "mm" -> valor / 1000;
            default -> throw new IllegalArgumentException("Unidad no válida: " + origen);
        };

        return switch (destino) {
            case "km" -> metros / 1000;
            case "m"  -> metros;
            case "mm" -> metros * 1000;
            default -> throw new IllegalArgumentException("Unidad no válida: " + destino);
        };
    }

    // Sobrecarga: asume metros (m) como unidad de origen base
    @Override
    public double convertir(String destino) {
        return convertir("m", destino);
    }

    @Override
    public String getDescripcion() {
        return "Conversor de distancia (km, m, mm)";
    }
}

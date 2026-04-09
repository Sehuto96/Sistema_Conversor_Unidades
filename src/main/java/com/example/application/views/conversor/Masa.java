package com.example.application.views.conversor;

public class Masa extends Conversor {

    // Constructor con double
    public Masa(double valor) {
        super(valor);
    }

    // Constructor sobrecargado con int
    public Masa(int valor) {
        super(valor);
    }

    // Convierte desde el origen especificado al destino especificado
    @Override
    public double convertir(String origen, String destino) {
        double gramos = switch (origen) {
            case "kg" -> valor * 1000;
            case "g"  -> valor;
            case "mg" -> valor / 1000;
            default -> throw new IllegalArgumentException("Unidad no válida: " + origen);
        };

        return switch (destino) {
            case "kg" -> gramos / 1000;
            case "g"  -> gramos;
            case "mg" -> gramos * 1000;
            default -> throw new IllegalArgumentException("Unidad no válida: " + destino);
        };
    }

    // Sobrecarga: asume gramos (g) como unidad de origen base
    @Override
    public double convertir(String destino) {
        return convertir("g", destino);
    }

    @Override
    public String getDescripcion() {
        return "Conversor de masa (kg, g, mg)";
    }
}

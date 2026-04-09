package com.example.application.views.conversor;

public class Volumen extends Conversor {

    // Constructor con double
    public Volumen(double valor) {
        super(valor);
    }

    // Constructor sobrecargado con int
    public Volumen(int valor) {
        super(valor);
    }

    // Convierte desde el origen especificado al destino especificado
    @Override
    public double convertir(String origen, String destino) {
        double litros = switch (origen) {
            case "l"  -> valor;
            case "ml" -> valor / 1000;
            case "m3" -> valor * 1000;
            default -> throw new IllegalArgumentException("Unidad no válida: " + origen);
        };

        return switch (destino) {
            case "l"  -> litros;
            case "ml" -> litros * 1000;
            case "m3" -> litros / 1000;
            default -> throw new IllegalArgumentException("Unidad no válida: " + destino);
        };
    }

    // Sobrecarga: asume litros (l) como unidad de origen base
    @Override
    public double convertir(String destino) {
        return convertir("l", destino);
    }

    @Override
    public String getDescripcion() {
        return "Conversor de volumen (l, ml, m3)";
    }
}

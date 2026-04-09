package com.example.application.views.conversor;

public interface Convertible {
    double convertir(String origen, String destino);
    double convertir(String destino); // sobrecarga: asume unidad base como origen
    String getDescripcion();
}

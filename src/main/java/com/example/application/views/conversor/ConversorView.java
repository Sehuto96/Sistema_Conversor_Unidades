package com.example.application.views.conversor;

import java.text.NumberFormat;
import java.util.Locale;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;

@Route("")
public class ConversorView extends VerticalLayout {

    public ConversorView() {

        // Título
        H2 titulo = new H2("Conversor de Unidades");

        // Tipo de conversión
        ComboBox<String> tipo = new ComboBox<>("Tipo");
        tipo.setItems("Masa", "Distancia", "Volumen");

        // Valor
        TextField valorInput = new TextField("Valor");

        // Unidades
        ComboBox<String> origen = new ComboBox<>("Origen");
        ComboBox<String> destino = new ComboBox<>("Destino");

        // Resultado
        Span resultado = new Span();

        // Botón
        Button convertirBtn = new Button("Convertir");

        // 🔄 Cambiar unidades según el tipo
        tipo.addValueChangeListener(e -> {
            String seleccion = e.getValue();

            if (seleccion == null) return;

            switch (seleccion) {
                case "Masa":
                    origen.setItems("kg", "g", "mg");
                    destino.setItems("kg", "g", "mg");
                    break;

                case "Distancia":
                    origen.setItems("km", "m", "mm");
                    destino.setItems("km", "m", "mm");
                    break;

                case "Volumen":
                    origen.setItems("l", "ml", "m3");
                    destino.setItems("l", "ml", "m3");
                    break;
            }
        });

        //  BOTÓN CON POLIMORFISMO
        convertirBtn.addClickListener(e -> {

            try {
                // Validación
                if (tipo.getValue() == null || origen.getValue() == null || destino.getValue() == null) {
                    resultado.setText("Complete todos los campos");
                    return;
                }

                double valor = Double.parseDouble(valorInput.getValue());

                Conversor conversor;

                switch (tipo.getValue()) {
                    case "Masa":
                        conversor = new Masa(valor);
                        break;
                    case "Distancia":
                        conversor = new Distancia(valor);
                        break;
                    case "Volumen":
                        conversor = new Volumen(valor);
                        break;
                    default:
                        resultado.setText("Seleccione un tipo");
                        return;
                }

                double res = conversor.convertir(
                        origen.getValue(),
                        destino.getValue()
                );

                //  FORMATO PARA PUNTOS 
                NumberFormat formato = NumberFormat.getInstance(new Locale("es", "CO"));
                formato.setMinimumFractionDigits(2);
                formato.setMaximumFractionDigits(20);

                String valorFormateado = formato.format(valor);
                String resultadoFormateado = formato.format(res);

                //  RESULTADO FINAL
                resultado.setText(
                    valorFormateado + " " + origen.getValue() + " = " +
                    resultadoFormateado + " " + destino.getValue()
                );

            } catch (Exception ex) {
                resultado.setText("Error: ingrese datos válidos");
            }
        });

        // Layout
        add(titulo, tipo, valorInput, origen, destino, convertirBtn, resultado);

        setAlignItems(Alignment.CENTER);
    }
}
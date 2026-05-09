package Ejercicio9;

import java.util.ArrayList;
import java.util.List;

public class Principal {
    public static void main(String[] args) throws Exception {
        Utilitario.MostrarMensaje("Medicamentos");        

        List<String> codigos = new ArrayList<>();
        List<String> nombres = new ArrayList<>();
        List<Integer> stocks = new ArrayList<>();
        List<Integer> minimos = new ArrayList<>();
        List<Double> precios = new ArrayList<>();
        int seleccion, cantidad;
        String buscado;
        Utilitario.MostrarMensaje("Ingrese los medicamentos del inventario");
        do {            
            codigos.add(Utilitario.IngresarTexto("Código del medicamento"));
            nombres.add(Utilitario.IngresarTexto("Nombre del medicamento"));
            stocks.add(Utilitario.IngresarEntero("Stock actual"));
            minimos.add(Utilitario.IngresarEntero("Cantidad mínima"));
            precios.add(Utilitario.IngresarDecimal("Precio"));
            seleccion = Utilitario.IngresarEntero("Ingrese 1 = registrar medicamento, 2 = salir");

        } while (seleccion != 2);

        do {
            seleccion = Utilitario.IngresarEntero("Ingrese 1 = venta, 2 = mínimos, 3 = inventario, 4 = reporte, 5 = salir ");
            switch (seleccion) {
                case 1:
                    do{
                        buscado=Utilitario.IngresarTexto("Ingrese medicamento a comprar");
                       cantidad=Utilitario.IngresarEntero("Ingrese cantidad a comprar");
                        Procesos.Venta(buscado, cantidad, codigos, nombres, stocks, minimos, precios);
                    }
                    while(Utilitario.IngresarTexto("Ingrese S para comprar otro medicamento u otra tecla para salir").equals("S"));
                    break;
                case 2:
                    Procesos.MostrarMinimos(codigos, nombres, stocks, minimos);
                    break;
                case 3:
                    Procesos.CalcularInventario(stocks, precios);
                    break;
                case 4:
                    Procesos.Informe(codigos, nombres, stocks, minimos, precios);
                    break;

                default:
                    break;
            }

        } while (seleccion != 5);
    }

}

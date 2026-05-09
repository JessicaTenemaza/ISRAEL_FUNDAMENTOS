package Ejercicio9;

import java.util.List;

public class Procesos {
    // Verifica si el medicamento tiene saldo
    public static boolean Saldo(int posicion, int cantidad, List<String> codigos, List<Integer> stocks) {
        return stocks.get(posicion) >= cantidad;
    }

    // Recupera posición del medicamento en la lista
    public static int PosicionLista(String buscado, List<String> codigos) {
        for (int i = 0; i < codigos.size(); i++) {
            if (buscado.equals(codigos.get(i)))
                return i;
        }
        return -1;
    }

    // Registra una venta
    public static void Venta(String buscado, int cantidad, List<String> codigos, List<String> nombres,
            List<Integer> stocks, List<Integer> minimos, List<Double> precios) {
        int posicion = PosicionLista(buscado, codigos);
        if (posicion != -1) {
            if (Saldo(posicion, cantidad, codigos, stocks))
                stocks.set(posicion, stocks.get(posicion) - cantidad);
            else
                Utilitario.MostrarMensaje("Medicamento " + buscado + " no tiene cantidad requerida");
        } else
            Utilitario.MostrarMensaje("Medicamento " + buscado + " no existe");

    }

    // Muestra mediamentos con mínimos menores
    public static void MostrarMinimos(List<String> codigos, List<String> nombres, List<Integer> stocks,
            List<Integer> minimos) {
        int stock, minimo;
        Utilitario.MostrarMensaje("\n----- Medicamentos con Stock Mínimo Menor -----");
        Utilitario.MostrarMensaje("Código\tNombre\tStock\tMínimo");
        for (int i = 0; i < codigos.size(); i++) {
            stock = stocks.get(i);
            minimo = minimos.get(i);

            if (stock < minimo)
                Utilitario.MostrarMensaje(codigos.get(i) + "\t" + nombres.get(i) + "\t" + stock + "\t" + minimo);
        }
    }

    // Calcula total valorizado del inventario
    public static void CalcularInventario(List<Integer> stocks, List<Double> precios) {
        double total = 0;

        Utilitario.MostrarMensaje("\n----- Valor económico del Inventario -----");
        for (int i = 0; i < stocks.size(); i++) {
            total += stocks.get(i) * precios.get(i);
        }
        Utilitario.MostrarMensaje("Total = " + total);
    }

    // Imprime un informe de los medicamentos
    public static void Informe(List<String> codigos, List<String> nombres, List<Integer> stocks, List<Integer> minimos,
            List<Double> precios) {
        Utilitario.MostrarMensaje("\n----- Informe de Inventario de Medicamentos -----");
        Utilitario.MostrarMensaje("Código\tNombre\tStock\tMínimo\tPrecio");
        for (int i = 0; i < nombres.size(); i++) {
            Utilitario.MostrarMensaje(
                    codigos.get(i) + "\t" + nombres.get(i) + "\t" + stocks.get(i) + "\t" + minimos.get(i) + "\t"
                            + precios.get(i));
        }
    }

}

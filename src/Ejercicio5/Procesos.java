package Ejercicio5;

public class Procesos {
    public static void VentasSucursal(double[][] precios, int[][] cantidades) {
        double total;
        for (int i = 0; i < precios[0].length; i++) {
            total = 0;
            for (int j = 0; j < precios.length; j++) {
                total += precios[j][i] * cantidades[j][i];
            }
            Utilitario.MostrarMensaje("Total venta sucursal " + (i + 1) + ": " + total);
        }
    }

    public static void VentasArticulo(double[][] precios, int[][] cantidades) {
        double total;
        for (int i = 0; i < precios.length; i++) {
            total = 0;
            for (int j = 0; j < precios[0].length; j++) {
                total += precios[i][j] * cantidades[i][j];
            }
            Utilitario.MostrarMensaje("Total venta artículo " + (i + 1) + ": " + total);
        }
    }
}

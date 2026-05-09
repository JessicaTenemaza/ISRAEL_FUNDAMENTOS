package Ejercicio5;

public class Principal {
    public static void main(String[] args) throws Exception {
        int m, n;
        Utilitario.MostrarMensaje("Ventas artículos en sucursales");
        double[][] matrizPrecios = { { 10.50, 11.00, 10.75 },
                { 7.25, 7.50, 7.75 },
                { 9.75, 9.50, 9.75 },
                { 8.00, 8.25, 8.50 } };
        Utilitario.ImprimeMatriz(matrizPrecios, "\nPrecios de artículos por sucursal");
        m = matrizPrecios.length;
        n = matrizPrecios[0].length;
        int[][] matrizCantidades = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                matrizCantidades[i][j] = Utilitario.IngresarEntero(
                        "Ingrese cantidad vendida del artículo " + (i + 1) + " para la sucursal " + (j + 1));
            }
        }

        Utilitario.ImprimeMatriz(matrizCantidades, "\nCantidades vendidas de artículos por sucursal");
        Procesos.VentasArticulo(matrizPrecios, matrizCantidades);
        Procesos.VentasSucursal(matrizPrecios, matrizCantidades);

    }
}

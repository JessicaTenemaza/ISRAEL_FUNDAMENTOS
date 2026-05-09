package Ejercicio6;

public class Principal {
    public static void main(String[] args) throws Exception {
        int m, n;
        Utilitario.MostrarMensaje("Ventas anuales");
        m = Utilitario.IngresarEntero("Ingrese número de vendedores");
        n = Utilitario.IngresarEntero("Ingrese número de años");
        double[][] matriz = new double[m][n];        
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++ ){
                matriz[i][j]=Utilitario.IngresarDecimal("Ingrese venta del vendedor " + (i+1) + " para el año " + (j+1));
            }
        }
        Utilitario.ImprimeMatriz(matriz, "\nVentas");
        Procesos.CalculaVentas(matriz);        
    }
}

package Ejercicio4;

public class Principal {
    public static void main(String[] args) throws Exception {
        int m, n, opcion = 0;
        Utilitario.MostrarMensaje("Operaciones sobre matrices");
        m = Utilitario.IngresarEntero("Ingrese número de filas");
        n = Utilitario.IngresarEntero("Ingrese número de columnas");
        int[][] matriz1 = new int[m][n];
        int[][] matriz2 = new int[m][n];
        Procesos.LlenarMatriz(matriz1);
        Procesos.LlenarMatriz(matriz2);
        Utilitario.ImprimeMatriz(matriz1, "Matriz 1");
        Utilitario.ImprimeMatriz(matriz2, "Matriz 2");
        while (opcion != 5) {
            opcion = Utilitario.IngresarEntero(
                    "\nIngrese opción: 1 = sumar, 2 = restar, 3 = multiplicar, 4 = transponer, 5 salir: ");

            if (opcion != 5)
                Procesos.OperarMatriz(matriz1, matriz2, opcion);
        }
    }
}

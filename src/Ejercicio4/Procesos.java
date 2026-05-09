package Ejercicio4;

import java.util.Random;

public class Procesos {
    public static void LlenarMatriz(int[][] matriz) {
        Random aleatorio = new Random();
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                matriz[i][j] = aleatorio.nextInt(100);
            }
        }
    }

    public static void OperarMatriz(int[][] matriz1, int[][] matriz2, int operacion) {
        int[][] matriz3;
        if (operacion == 3 && matriz1[0].length != matriz2.length){
            Utilitario.MostrarMensaje("Solo puede multiplicar si columas de matriz 1 son iguales a filas de matriz 2");
            return;
        }        
        if (operacion == 4)
            matriz3 = new int[matriz1[0].length][matriz1.length];
        else
            matriz3 = new int[matriz1.length][matriz1[0].length];
        String titulo = "";
        //Recorre filas
        for (int i = 0; i < matriz1.length; i++) {
            //Recorre columnas
            for (int j = 0; j < matriz1[i].length; j++) {
                switch (operacion) {
                    case 1:
                        matriz3[i][j] = matriz1[i][j] + matriz2[i][j];
                        titulo = "Matriz suma";
                        break;
                    case 2:
                        matriz3[i][j] = matriz1[i][j] - matriz2[i][j];
                        titulo = "Matriz resta";
                        break;
                    case 3:
                        //Recorre toda la fila i en matriz 1 + toda la columna j de matriz 2
                        for(int k=0; k<matriz1[0].length; k++){
                            matriz3[i][j] += matriz1[i][k] * matriz2[k][j];
                        }                        
                        titulo = "Matriz producto";
                        break;
                    case 4:                        
                        matriz3[j][i] = matriz1[i][j];
                        titulo = "Matriz transpuesta";
                        break;
                }

            }
        }
        Utilitario.ImprimeMatriz(matriz3, titulo);
    }

}

package Ejercicio2;

import java.util.Random;

public class Procesos {
    public static void LlenarVector(int[] vector) {
        Random aleatorio = new Random();
        for (int i = 0; i < vector.length; i++) {
            vector[i] = aleatorio.nextInt(100);
        }
    }

    public static int PosicionElemento(int buscado, int[] vector) {
        for (int i = 0; i < vector.length; i++) {
            if (buscado == vector[i])
                return i;
        }
        return -1;
    }

    public static int[] VectorImpar(int[] vector) {
        int[] impar = new int[vector.length / 2];
        int contador = 0;
        // Recorre solo posiciones impares
        for (int i = 1; i < vector.length; i = i + 2) {
            impar[contador++] = vector[i];
        }
        return impar;
    }

    public static int[] Mayores20(int[] vector) {
        int[] mayor = new int[vector.length];
        int contador = 0;
        for (int i = 0; i < vector.length; i++) {
            if (vector[i] > 20) {
                mayor[contador++] = vector[i];
            }
        }
        int[] nuevo = new int[contador];
        for (int j = 0; j < contador; j++) {
            nuevo[j] = mayor[j];
        }
        return nuevo;
    }
}

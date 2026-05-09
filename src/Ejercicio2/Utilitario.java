package Ejercicio2;

import java.util.Scanner;

public class Utilitario {
    static Scanner teclado = new Scanner(System.in);

    public static void MostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public static int IngresarEntero(String mensaje) {
        System.out.print(mensaje + ": ");
        return teclado.nextInt();
    }

    public static void ImprimeVector(int[] vector) {
        for (int i = 0; i < vector.length; i++) {
            System.out.print(vector[i] + "\t");
        }
        System.out.println();
    }    
}

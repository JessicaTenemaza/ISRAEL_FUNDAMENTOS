package Ejercicio1;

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

    public static String IngresarTexto(String mensaje) {
        System.out.print(mensaje + ": ");
        return teclado.next();
    }

    public static void ImprimeArreglo(String[] arreglo) {
        for (int i = 0; i < arreglo.length; i++) {
            System.out.print(arreglo[i] + "\t");
        }
        System.out.println();
    }    
}

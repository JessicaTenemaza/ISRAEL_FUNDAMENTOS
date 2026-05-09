package Ejercicio6;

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

    public static double IngresarDecimal(String mensaje) {
        System.out.print(mensaje + ": ");
        return teclado.nextDouble();
    }

    public static void ImprimeMatriz(double[][] matriz, String titulo) {  
        System.out.println(titulo);   
        for (double[] fila : matriz) {
            for (double dato : fila) {
                System.out.printf("%.2f\t", dato);
            }
            System.out.println();
        }
    }        
}

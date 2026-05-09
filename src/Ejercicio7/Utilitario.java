package Ejercicio7;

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

    public static double IngresarDecimal(String mensaje) {
        System.out.print(mensaje + ": ");
        return teclado.nextDouble();
    }

    public static void ImprimirNotas(String[] codigos, int[] materias, double[] calificaciones) {
        System.out.println("\nEstudiante\tMateria\tCalificación");
        for (int i = 0; i < codigos.length; i++) {
            System.out.println(codigos[i] + "\t" + materias[i] + "\t" + calificaciones[i]);
        }
    }

}

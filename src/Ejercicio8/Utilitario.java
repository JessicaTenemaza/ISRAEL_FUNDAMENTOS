package Ejercicio8;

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

    public static void ImprimeDato(String dato) {        
            System.out.print(dato);        
    }

    public static void ImprimeDato(int dato) {        
            System.out.print(dato);        
    }


}

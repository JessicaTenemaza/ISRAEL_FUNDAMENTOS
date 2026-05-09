package Ejercicio6;

import java.util.Random;

public class Procesos {
    public static void LlenarMatriz(double[][] matriz) {
        Random aleatorio = new Random();
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                matriz[i][j] = aleatorio.nextDouble(10000);
            }
        }
    }

    public static void CalculaVentas(double[][] matriz){
        double total=0, anio;
        //Recorre columnas (años)
        for (int i = 0; i < matriz[0].length; i++) {
            anio=0;
            //Recorre filas (vendedores)
            for (int j = 0; j < matriz.length; j++) {
                total+= matriz[j][i];
                anio+= matriz[j][i];
            }
            Utilitario.MostrarMensaje("Total ventas año " + (i+1) + ": " + anio);
        }
        Utilitario.MostrarMensaje("Total ventas empresa " + total);
    }        
}

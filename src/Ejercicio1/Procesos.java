package Ejercicio1;

public class Procesos {
    public static String[] ReprobadosTotal(String[] matematica, String[] ingles) {
        String[] ambas = new String[matematica.length];
        int contador = 0;
        // Buscar coincidencias
        for (int i = 0; i < matematica.length; i++) {
            for (int j = 0; j < ingles.length; j++) {
                if (matematica[i].equals(ingles[j])) {
                    // Almacenar en posición de contador
                    ambas[contador++] = matematica[i];
                }
            }
        }
        // Crear nuevo arreglo de dimesión de las coincidencias
        String[] nuevo = new String[contador];
        for (int j = 0; j < nuevo.length; j++) {
            nuevo[j] = ambas[j];
        }
        return nuevo;
    }
}

package Ejercicio3;

public class Procesos {
    public static String BuscaEmpleado(String[][] empleados, String buscado) {
        for (int i = 0; i < empleados.length; i++) {
            if (buscado.equals(empleados[i][0]))
                return empleados[i][1];
        }
        return "";
    }
}

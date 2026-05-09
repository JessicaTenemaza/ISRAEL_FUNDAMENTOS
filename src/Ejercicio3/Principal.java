package Ejercicio3;

public class Principal {
    public static void main(String[] args) throws Exception {
        int n, opcion = 0;
        String buscado;
        Utilitario.MostrarMensaje("Empleados");
        n = Utilitario.IngresarEntero("Ingrese número de emplados");
        String[][] empleados = new String[n][2];

        for (int i = 0; i < n; i++) {
            empleados[i][0] = Utilitario.IngresarTexto("Ingrese código del empleado " + (i + 1));
            empleados[i][1] = Utilitario.IngresarTexto("Ingrese nombre del empleado " + (i + 1));
        }

        while (opcion == 0) {
            buscado = Procesos.BuscaEmpleado(empleados,
                    Utilitario.IngresarTexto("\nIngrese código de trabajador a buscar"));
            if (buscado.equals(""))
                Utilitario.MostrarMensaje("Empleado no existe");
            else
                Utilitario.MostrarMensaje("Nombre del empleado buscado: " + buscado);
            opcion = Utilitario.IngresarEntero("\nDigite 0 para buscar otro empleado u otro número para salir");
        }

    }
}

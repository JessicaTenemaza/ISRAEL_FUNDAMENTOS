package Ejercicio7;

public class Principal {
    public static void main(String[] args) throws Exception {
        Utilitario.MostrarMensaje("Calificaciones de estudiantes");
        int cantidad;
        cantidad = Utilitario.IngresarEntero("Ingrese cantidad de estudiantes");
        // Total de filas es cantidad de estudiantes * 8 materias
        String[] codigos = new String[cantidad * 8];
        int[] materias = new int[cantidad * 8];
        double[] calificaciones = new double[cantidad * 8];
        // Recorrer estudiantes
        for (int i = 0; i < cantidad; i++) {
            // Código de estudiantes según cantidad
            codigos[(i * 8)] = Utilitario.IngresarTexto("Ingrese código del estudiante " + (i + 1));
            // Recorrer materias
            for (int j = 0; j < 8; j++) {
                if (j > 0)
                    codigos[(i * 8) + j] = codigos[(i * 8)]; // Código de estudiante de 8 materias es el mismo para i
                materias[(i * 8) + j] = j + 1; // Materias tiene 8 códigos según j
                calificaciones[(i * 8) + j] = Utilitario.IngresarDecimal("Ingrese calificación materia " + (j + 1));
            }
        }
        Utilitario.ImprimirNotas(codigos, materias, calificaciones);
        Procesos.ProcesaEstudiantes(codigos, calificaciones);
        Procesos.ProcesaMaterias(materias, calificaciones, cantidad);
    }
}

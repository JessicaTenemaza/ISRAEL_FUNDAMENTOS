package Ejercicio7;

public class Procesos {
    public static void ProcesaEstudiantes(String[] codigos, double[] calificaciones) {
        double total, mayor = 0;
        int posicion = -1;

        // Recorre estudiantes
        for (int i = 0; i < codigos.length / 8; i++) {
            // Recorre materias de estudiante i
            total = 0;
            for (int j = 0; j < 8; j++) {
                total += calificaciones[(i * 8) + j];
            }
            Utilitario.MostrarMensaje("Estudiante: " + codigos[i * 8] + "\t" + "Promedio: " + total / 8);
            // Almacena el promedio mayor
            if (total / 8 > mayor) {
                mayor = total / 8;
                posicion = i * 8;
            }            
        }
        Utilitario.MostrarMensaje("\nEstudiante mejor promedio: " + codigos[posicion] + "\tPromedio: " + mayor + "\n");
    }

    public static void ProcesaMaterias(int[] materias, double[] calificaciones, int estudiantes) {
        double total;
        int aprobados, reprobados;
        // Recorre materias
        for (int i = 0; i < 8; i++) {
            // Recorre estudiantes
            total = 0;
            aprobados=0;
            reprobados=0;
            for (int j = i; j < calificaciones.length; j = j + 8) {
                total += calificaciones[j];
                if (calificaciones[j]>=7)
                    aprobados++;
                else
                    reprobados++;
            }
            Utilitario.MostrarMensaje("Materia: " + materias[i] + "\t" + "Promedio: " + total / estudiantes);
            Utilitario.MostrarMensaje("Materia: " + materias[i] + "\t" + "Aprobados: " + aprobados + "\tReprobados: " + reprobados);
        }
    }
}

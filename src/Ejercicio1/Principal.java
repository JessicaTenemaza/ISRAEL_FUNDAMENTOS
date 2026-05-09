package Ejercicio1;

public class Principal {
    public static void main(String[] args) throws Exception {
        int n;
        Utilitario.MostrarMensaje("Arreglos");
        n = Utilitario.IngresarEntero("Ingrese cantidad de estudiantes");
        String[] matematica = new String[n];
        String[] ingles = new String[n];
        String[] ambas = new String[n];
        Utilitario.MostrarMensaje("\nEstudiantes reprobados en Matemática");
        for (int i = 0; i < matematica.length; i++) {
            matematica[i] = Utilitario.IngresarTexto("Ingrese cédula " + (i+1));
        }
        Utilitario.MostrarMensaje("\nEstudiantes reprobados en Inglés");
        for (int i = 0; i < ingles.length; i++) {
            ingles[i] = Utilitario.IngresarTexto("Ingrese cédula " + (i+1));
        }
        Utilitario.MostrarMensaje("\nArreglo estudiantes reprobados en Matemática");
        Utilitario.ImprimeArreglo(matematica);
        Utilitario.MostrarMensaje("\nArreglo estudiantes reprobados en Inglés");
        Utilitario.ImprimeArreglo(ingles);
        Utilitario.MostrarMensaje("\nArreglo estudiantes reprobados en ambas materias");
        ambas = Procesos.ReprobadosTotal(matematica, ingles);
        Utilitario.ImprimeArreglo(ambas);
    }
}

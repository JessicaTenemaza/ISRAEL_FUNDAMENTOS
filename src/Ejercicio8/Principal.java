package Ejercicio8;

public class Principal {
    public static void main(String[] args) throws Exception {
        Utilitario.MostrarMensaje("Eficiencia de operarios");        
        int cantidad;
        cantidad = Utilitario.IngresarEntero("Ingrese cantidad de trabajadores");
        String[] codigo = new String[cantidad];
        int[] ausencias = new int[cantidad];
        int[] defectuosos = new int[cantidad];
        int[] producidos = new int[cantidad];
        int[] grados = new int[cantidad];
        // llenar datos
        for (int i = 0; i < cantidad; i++) {
            Utilitario.MostrarMensaje("----- Trabajador " + (i+1) +" -----");
            codigo[i] = Utilitario.IngresarTexto("Ingrese código del trabajador");
            ausencias[i] = Utilitario.IngresarEntero("Ingrese horas de ausencia");
            defectuosos[i] = Utilitario.IngresarEntero("Ingrese pupitres defectuosos");
            producidos[i] = Utilitario.IngresarEntero("Ingrese pupitres producidos");
            //Asigna grado
            grados[i] = Procesos.AsignaGrado(ausencias[i], defectuosos[i], producidos[i]);
        }
        //imprimir resultados
        Utilitario.MostrarMensaje("----- Informe -----");
        Utilitario.ImprimeDato("Código\tAusencias\tDefectuosos\tPJroducidos\tGrado\n");
        for(int i=0; i<cantidad; i++){
            Utilitario.ImprimeDato(codigo[i]+"\t");
            Utilitario.ImprimeDato(ausencias[i]+"\t");
            Utilitario.ImprimeDato(defectuosos[i]+"\t");
            Utilitario.ImprimeDato(producidos[i]+"\t");            
            Utilitario.ImprimeDato(grados[i]+"\t\n");
        }

        
    }
}

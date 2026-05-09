package Ejercicio2;

public class Principal {
    public static void main(String[] args) throws Exception {
        int[] vector = new int[20], impar, mayor;
        int buscado, posicion;
        Utilitario.MostrarMensaje("Vector original");
        Procesos.LlenarVector(vector);
        Utilitario.ImprimeVector(vector);
        buscado = Utilitario.IngresarEntero("\nIngrese número a buscar");
        posicion = Procesos.PosicionElemento(buscado, vector);
        if (posicion == -1)
            Utilitario.MostrarMensaje("El número " + buscado + " no se encuentra en el vector");
        else
            Utilitario.MostrarMensaje("El número " + buscado + " se encuentra en el vector en la posición " + posicion);
        impar = Procesos.VectorImpar(vector);
        Utilitario.MostrarMensaje("\nVector de posiciones impares");
        Utilitario.ImprimeVector(impar);
        Utilitario.MostrarMensaje("\nNúmeros mayores a 20 en vector impar");
        mayor = Procesos.Mayores20(impar);
        Utilitario.ImprimeVector(mayor);
    }

}

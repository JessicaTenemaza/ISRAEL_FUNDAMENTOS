package Ejercicio10;

import java.util.ArrayList;
import java.util.List;

public class Principal {
    public static void main(String[] args) throws Exception {
        Utilitario.MostrarMensaje("Pedidos");        

        List<String> clientes = new ArrayList<>();
        List<String> platos = new ArrayList<>();
        List<Integer> cantidades = new ArrayList<>();        
        List<Double> precios = new ArrayList<>();
        int seleccion;        
        Utilitario.MostrarMensaje("Ingrese los pedidos al restaurante");
        do {            
            clientes.add(Utilitario.IngresarTexto("Nombre del cliente"));
            platos.add(Utilitario.IngresarTexto("Nombre del plato"));
            cantidades.add(Utilitario.IngresarEntero("Cantidad"));            
            precios.add(Utilitario.IngresarDecimal("Precio unitario"));
            seleccion = Utilitario.IngresarEntero("Ingrese 1 = registrar pedido, 2 = salir");

        } while (seleccion != 2);
        
        Procesos.MostrarPedidos(clientes, platos, cantidades, precios);        
        Procesos.PedidoMayor(clientes, platos, cantidades, precios);
Utilitario.MostrarMensaje("\nIngreso total del restaurante: " + Procesos.TotalRestaurante(cantidades, precios));        
    }
}

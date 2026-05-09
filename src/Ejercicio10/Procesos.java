package Ejercicio10;

import java.util.List;

public class Procesos {

    private static double CalcularDescuento(int cantidad, double precio){
        if (cantidad*precio>50)
            return cantidad*precio*0.1;
        else return 0;
    }

    public static double TotalRestaurante(List<Integer> cantidades, List<Double> precios){
        double total=0;
        for(int i=0;i<cantidades.size();i++){
            total+=cantidades.get(i)*precios.get(i)-CalcularDescuento(cantidades.get(i), precios.get(i));
        }
        return total;
    }

    private static double TotalPedido(int cantidad, double precio){
        return cantidad*precio-CalcularDescuento(cantidad, precio);
    }

    public static void MostrarPedidos(List<String> clientes, List<String> platos, List<Integer> cantidades, List<Double> precios){
    Utilitario.MostrarMensaje("\nTotal de pedidos\nCliente\tPlato\tCantidad\tPrecio\tTotal");
        for(int i=0; i<clientes.size(); i++){
            Utilitario.MostrarMensaje(clientes.get(i) + "\t"
        + platos.get(i)+ "\t" + cantidades.get(i) + "\t" + precios.get(i) + "\t" 
        + TotalPedido(cantidades.get(i), precios.get(i)));
        }
    }

    public static void PedidoMayor(List<String> clientes, List<String> platos, List<Integer> cantidades, List<Double> precios){
        int posicion=0;
        for(int i=0; i<clientes.size()-1; i++){
            if (TotalPedido(cantidades.get(i+1), precios.get(i+1)) > TotalPedido(cantidades.get(i), precios.get(i)))
                posicion=i+1;
        }                
        Utilitario.MostrarMensaje("\nPedido de mayor valor\n"+clientes.get(posicion) + "\t"
        + platos.get(posicion)+ "\t" + cantidades.get(posicion) + "\t" + precios.get(posicion) + "\t" 
        + TotalPedido(cantidades.get(posicion), precios.get(posicion)));
    }
}

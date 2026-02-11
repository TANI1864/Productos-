package org.example;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<Producto> listaProductos = new ArrayList<>();


        listaProductos.add(new Producto(1, "Cuaderno", 2500000));
        listaProductos.add(new Producto(2, "Mouse", 80000));
        listaProductos.add(new Producto(3, "Tablet", 150000));


        System.out.println("LISTA DE PRODUCTOS");
        for (Producto p : listaProductos) {
            System.out.println(p);
        }


        Pedidos pedido1 = new Pedidos(1001);
        pedido1.agregarProducto(listaProductos.get(0));
        pedido1.agregarProducto(listaProductos.get(2));

        Pedidos pedido2 = new Pedidos(1002);
        pedido2.agregarProducto(listaProductos.get(0));
        pedido2.agregarProducto(listaProductos.get(2));


        System.out.println("\nDETALLE DEL PEDIDO");
        pedido1.mostrarDetalle();

        System.out.println("\nDETALLE DEL PEDIDO");
        pedido2.mostrarDetalle();
    }
}
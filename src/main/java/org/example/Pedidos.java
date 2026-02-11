package org.example;

import java.util.ArrayList;

public class Pedidos {

    private int numeroPedidos;
    private ArrayList<Producto> producto;


    public Pedidos() {
        producto = new ArrayList<>();
    }


    public Pedidos(int numeroPedido) {
        this.numeroPedidos = numeroPedido;
        this.producto = new ArrayList<>();
    }


    public int getNumeroPedido() {
        return numeroPedidos;
    }

    public void setNumeroPedido(int numeroPedido) {
        this.numeroPedidos = numeroPedido;
    }

    public ArrayList<Producto> getProductos() {
        return producto;
    }

    public void agregarProducto(Producto producto) {
        producto.add(producto);
    }

    public double calcularTotal() {
        double total = 0;
        for (Producto p : producto) {
            total += p.getPrecio();
        }
        return total;
    }

    public void mostrarDetalle() {
        System.out.println("Pedido N°: " + numeroPedidos);
        for (Producto p : producto) {
            System.out.println(p);
        }
        System.out.println("Total: $" + calcularTotal());
    }
}
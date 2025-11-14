package com.clases;

import java.util.ArrayList;

public class TiendaElectronica {

    private ArrayList<ProductoElectrodomestico> listaDeProductos;

    public TiendaElectronica() {
        listaDeProductos = new ArrayList<>();
    }

    public void agregarProducto(ProductoElectrodomestico producto) {
        listaDeProductos.add(producto);
        System.out.println("Producto agregado al inventario: " + producto.getNombre());
    }

    public void mostrarProductos() {
        System.out.println("=== Productos en el inventario ===");
        if (listaDeProductos.isEmpty()) {
            System.out.println("No hay productos en el inventario.");
        } else {
            for (ProductoElectrodomestico producto : listaDeProductos) {
                producto.mostrarInformacion();
                System.out.println("---------------------------------");
            }
        }
    }

    public ProductoElectrodomestico buscarProductoPorNombre(String nombre) {
        for (ProductoElectrodomestico producto : listaDeProductos) {
            if (producto.getNombre().equalsIgnoreCase(nombre)) {
                return producto;
            }
        }
        return null;
    }

    public void realizarVenta(String nombreProducto) {
        ProductoElectrodomestico producto = buscarProductoPorNombre(nombreProducto);

        if (producto == null) {
            System.out.println("Producto no encontrado: " + nombreProducto);
            return;
        }

        int cantidadActual = producto.getCantidadDisponible();

        if (cantidadActual > 0) {
            producto.setCantidadDisponible(cantidadActual - 1);
            System.out.println("Venta realizada: " + producto.getNombre() +
                               " | Cantidad restante: " + producto.getCantidadDisponible());
        } else {
            System.out.println("Producto agotado: " + producto.getNombre());
        }
    }
}
package com.clases;

public class Televisor extends ProductoElectrodomestico {

    private double tamanoPantalla;
    private String resolucion;

    public Televisor(String nombre, double precio, int cantidadDisponible,
                     double tamanoPantalla, String resolucion) {
        super(nombre, precio, cantidadDisponible);
        this.tamanoPantalla = tamanoPantalla;
        this.resolucion = resolucion;
    }

    public double getTamanoPantalla() {
        return tamanoPantalla;
    }

    public void setTamanoPantalla(double tamanoPantalla) {
        this.tamanoPantalla = tamanoPantalla;
    }

    public String getResolucion() {
        return resolucion;
    }

    public void setResolucion(String resolucion) {
        this.resolucion = resolucion;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("=== Televisor ===");
        System.out.println("Nombre: " + getNombre());
        System.out.println("Precio: $" + getPrecio());
        System.out.println("Cantidad disponible: " + getCantidadDisponible());
        System.out.println("Tamano de pantalla: " + tamanoPantalla + " pulgadas");
        System.out.println("Resolucion: " + resolucion);
    }
}
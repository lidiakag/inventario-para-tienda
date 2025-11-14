package com;

import com.clases.TiendaElectronica;
import com.clases.Televisor;
import com.clases.ComputadoraPortatil;

public class Application {
    public static void main(String[] args) {

        TiendaElectronica tienda = new TiendaElectronica();

        Televisor tv1 = new Televisor(
                "TV Samsung 50\"",
                399990.0,
                5,
                50.0,
                "4K"
        );

        Televisor tv2 = new Televisor(
                "TV LG 32\"",
                199990.0,
                3,
                32.0,
                "Full HD"
        );

        ComputadoraPortatil laptop1 = new ComputadoraPortatil(
                "Notebook Asus Vivobook",
                549990.0,
                4,
                "Asus",
                16,
                "ASU-12345"
        );

        ComputadoraPortatil laptop2 = new ComputadoraPortatil(
                "MacBook Air M2",
                1199990.0,
                2,
                "Apple",
                8,
                "APL-98765"
        );

        tienda.agregarProducto(tv1);
        tienda.agregarProducto(tv2);
        tienda.agregarProducto(laptop1);
        tienda.agregarProducto(laptop2);

        System.out.println();
        tienda.mostrarProductos();

        System.out.println();
        tienda.realizarVenta("TV Samsung 50\"");
        tienda.realizarVenta("TV Samsung 50\"");
        tienda.realizarVenta("Notebook Asus Vivobook");
        tienda.realizarVenta("MacBook Air M2");
        tienda.realizarVenta("Consola Nintendo Switch");

        System.out.println();
        tienda.mostrarProductos();
    }
}
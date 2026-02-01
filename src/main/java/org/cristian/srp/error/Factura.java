package org.cristian.srp.error;

import java.util.List;

public class Factura {
    // Atributos.
    private double total;
    private List<Item> items;

    // Otros mètodos.
    public double calcularTotal(){
        return this.items.stream().mapToDouble(Item::getPrecio).sum();
    }

    public void imprimirFactura(){
        System.out.println("IMPRIMIENDO FACTURA.");

        items.forEach(item -> System.out.println("El nombre es: " + item.getNombre() + " El precio es: $" + item.getPrecio() + "."));
    }

    public void guardarBD(){
        System.out.println("Guardando en BD.");
    }
}
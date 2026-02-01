package org.cristian.srp.check;

public class ImpresoraFactura {

    public void imprimirFactura(Factura factura){
        System.out.println("IMPRIMIENDO FACTURA.");
        factura.getItems().forEach(item -> System.out.println("El nombre es: " + item.getNombre() + " El precio es: $" + item.getPrecio() + "."));
    }
}
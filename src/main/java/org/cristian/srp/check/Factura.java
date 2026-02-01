package org.cristian.srp.check;

import org.cristian.srp.error.Item;

import java.util.List;

public class Factura {
    // Atributos.
    private double total;
    private List<Item> items;

    // Otros mètodos.
    public double calcularTotal(){
        return this.items.stream().mapToDouble(Item::getPrecio).sum();
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public List<Item> getItems() {
        return items;
    }

    public void setItems(List<Item> items) {
        this.items = items;
    }
}
package org.cristian.srp.check;

public class Item {
    // Atributos.
    private String nombre;
    private double precio;

    // Constructor vacío.
    public Item(){

    }

    // Métodos getters y setters.
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
}
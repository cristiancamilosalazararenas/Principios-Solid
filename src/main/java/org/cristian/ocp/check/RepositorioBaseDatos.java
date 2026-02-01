package org.cristian.ocp.check;

public class RepositorioBaseDatos implements RepositorioFactura{
    @Override
    public void guardar(Factura factura) {
        System.out.println("Guardando en BD.");
    }
}
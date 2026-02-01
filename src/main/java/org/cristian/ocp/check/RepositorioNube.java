package org.cristian.ocp.check;

public class RepositorioNube implements RepositorioFactura{
    @Override
    public void guardar(Factura factura) {
        System.out.println("Guardando en la nube.");
    }
}
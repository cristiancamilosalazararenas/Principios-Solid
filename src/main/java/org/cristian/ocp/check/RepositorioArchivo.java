package org.cristian.ocp.check;

public class RepositorioArchivo implements RepositorioFactura{

    @Override
    public void guardar(Factura factura) {
        System.out.println("Guardando en archivo.");
    }
}
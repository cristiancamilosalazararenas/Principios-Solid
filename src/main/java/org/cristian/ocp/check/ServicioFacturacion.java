package org.cristian.ocp.check;

public class ServicioFacturacion {
    private RepositorioFactura repositorio;

    public ServicioFacturacion(RepositorioFactura repositorio) {
        this.repositorio = repositorio;
    }

    public void procesarFactura(Factura factura) {
        // Lógica de negocio...
        repositorio.guardar(factura); // Funciona con cualquier implementación
    }
}
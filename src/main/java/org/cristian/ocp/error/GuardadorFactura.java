package org.cristian.ocp.error;

public class GuardadorFactura {
    public void guardar(Factura factura, String tipo) {
        if (tipo.equals("archivo")) {
            System.out.println("Guardando en TXT...");
        } else if (tipo.equals("db")) {
            System.out.println("Guardando en MariaDB...");
        }
        // Si quiero guardar en la nube, debo MODIFICAR esta clase y añadir otro 'else if'
    }
}

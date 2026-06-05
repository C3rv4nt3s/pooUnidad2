/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller18;

public class BancaVirtual
        implements Transferencia,
                   PagoFactura {

    @Override
    public void transferir() {

        System.out.println(
                "Transferencia realizada."
        );
    }

    @Override
    public void pagarFactura() {

        System.out.println(
                "Factura pagada."
        );
    }
}

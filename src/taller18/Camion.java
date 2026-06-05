/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller18;

public class Camion
        implements Conducible,
                   Cargable {

    @Override
    public void conducir() {

        System.out.println(
                "Conduciendo camión."
        );
    }

    @Override
    public void cargarMercancia() {

        System.out.println(
                "Cargando mercancía."
        );
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller19;

public class AlmacenamientoLocal
        implements Almacenamiento {

    @Override
    public void guardar(
            String archivo
    ) {

        System.out.println(
                "Guardando "
                + archivo
                + " localmente."
        );
    }

    @Override
    public void recuperar(
            String archivo
    ) {

        System.out.println(
                "Recuperando "
                + archivo
                + " localmente."
        );
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller19;

public class GestorArchivos {

    private Almacenamiento almacenamiento;

    public GestorArchivos(
            Almacenamiento almacenamiento
    ) {

        this.almacenamiento =
                almacenamiento;
    }

    public void procesarArchivo(
            String archivo
    ) {

        almacenamiento.guardar(
                archivo
        );

        almacenamiento.recuperar(
                archivo
        );
    }
}

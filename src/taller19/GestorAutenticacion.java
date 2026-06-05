/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller19;

public class GestorAutenticacion {

    private ServicioAutenticacion servicio;

    public GestorAutenticacion(
            ServicioAutenticacion servicio
    ) {
        this.servicio = servicio;
    }

    public void iniciarSesion(
            String usuario,
            String clave
    ) {

        if (servicio.autenticar(
                usuario,
                clave
        )) {

            System.out.println(
                    "Acceso concedido."
            );

        } else {

            System.out.println(
                    "Acceso denegado."
            );
        }
    }
}

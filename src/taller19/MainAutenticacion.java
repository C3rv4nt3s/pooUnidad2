/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller19;

public class MainAutenticacion {

    public static void main(String[] args) {

        ServicioAutenticacion local =
                new AutenticacionLocal();

        GestorAutenticacion gestor =
                new GestorAutenticacion(local);

        gestor.iniciarSesion(
                "admin",
                "1234"
        );

        ServicioAutenticacion oauth =
                new AutenticacionOAuth();

        gestor =
                new GestorAutenticacion(
                        oauth
                );

        gestor.iniciarSesion(
                "alex",
                "clave"
        );
    }
}

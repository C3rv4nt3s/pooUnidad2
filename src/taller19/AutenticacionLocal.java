/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller19;

public class AutenticacionLocal
        implements ServicioAutenticacion {

    @Override
    public boolean autenticar(
            String usuario,
            String clave
    ) {

        return usuario.equals("admin")
                && clave.equals("1234");
    }
}

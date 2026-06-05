/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller18;

public class MainMantenimiento {

    public static void main(String[] args) {

        Tecnico tecnico =
                new Tecnico();

        PersonalLimpieza limpieza =
                new PersonalLimpieza();

        tecnico.reparar();

        limpieza.limpiar();
    }
}

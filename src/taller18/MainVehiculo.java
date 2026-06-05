/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller18;

public class MainVehiculo {

    public static void main(String[] args) {

        Coche coche =
                new Coche();

        Camion camion =
                new Camion();

        coche.conducir();

        camion.conducir();

        camion.cargarMercancia();
    }
}

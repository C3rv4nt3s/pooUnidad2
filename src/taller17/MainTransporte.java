/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller17;

public class MainTransporte {

    public static void main(String[] args) {

        Transporte transporte1 =
                new Bicicleta();

        Transporte transporte2 =
                new Coche();

        transporte1.mover();
        transporte2.mover();
    }
}

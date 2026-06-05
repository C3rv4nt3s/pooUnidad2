/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller18;

public class MainBanco {

    public static void main(String[] args) {

        Cajero cajero =
                new Cajero();

        BancaVirtual banca =
                new BancaVirtual();

        cajero.retirar();

        banca.transferir();

        banca.pagarFactura();
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller19;

public class MainArchivos {

    public static void main(String[] args) {

        Almacenamiento local =
                new AlmacenamientoLocal();

        GestorArchivos gestor =
                new GestorArchivos(local);

        gestor.procesarArchivo(
                "reporte.pdf"
        );

        Almacenamiento nube =
                new AlmacenamientoNube();

        gestor =
                new GestorArchivos(
                        nube
                );

        gestor.procesarArchivo(
                "datos.xlsx"
        );
    }
}

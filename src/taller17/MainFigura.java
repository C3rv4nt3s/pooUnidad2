/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller17;

public class MainFigura {

    public static void main(String[] args) {

        Figura figura1 = new Circulo(5);
        Figura figura2 = new Rectangulo(4, 6);

        System.out.println(
                "Área círculo: "
                + figura1.calcularArea()
        );

        System.out.println(
                "Área rectángulo: "
                + figura2.calcularArea()
        );
    }
}

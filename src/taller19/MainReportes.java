/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller19;

public class MainReportes {

    public static void main(String[] args) {

        GeneradorReporte pdf =
                new ReportePDF();

        GestorReportes gestor =
                new GestorReportes(pdf);

        gestor.generarReporte();

        GeneradorReporte excel =
                new ReporteExcel();

        gestor =
                new GestorReportes(
                        excel
                );

        gestor.generarReporte();
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calculodescuento;

/**
 *
 * @author Joel Solorzano
 */
public class CalculoDescuento {

    public static double calcularDescuento(double montoTotal, double porcentajeDescuento) {
        return montoTotal * (porcentajeDescuento / 100.0);
    }
    public static double calcularDescuento(double montoTotal) {
        return calcularDescuento(montoTotal, 10.0);  // Llama al método anterior con 10%
    }
     public static void main(String[] args) {
         double montoCompra1 = 200.0;
        double montoCompra2 = 600.0;
        double porcentajePersonalizado = 15.0;
        System.out.println("=== Compra 1 con el 10% de descuento ===");
        double descuento1 = calcularDescuento(montoCompra1);
        double montoFinal1 = montoCompra1 - descuento1;
        System.out.println("Monto total de la compra: $" + montoCompra1);
        System.out.println("Descuento aplicado (10%): $" + String.format("%.2f", descuento1));
        System.out.println("Monto final a pagar: $" + String.format("%.2f", montoFinal1));
        System.out.println();
        System.out.println("=== Compra 2 con el 15% de descuento ===");
        double descuento2 = calcularDescuento(montoCompra2, porcentajePersonalizado);
        double montoFinal2 = montoCompra2 - descuento2;
        System.out.println("Monto total: $" + montoCompra2);
        System.out.println("Descuento aplicado (" + porcentajePersonalizado + "%): $" + String.format("%.2f", descuento2));
        System.out.println("Monto final a pagar: $" + String.format("%.2f", montoFinal2));
     }
    }


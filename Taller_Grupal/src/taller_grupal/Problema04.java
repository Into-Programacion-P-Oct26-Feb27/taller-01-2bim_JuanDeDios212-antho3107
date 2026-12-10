/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller_grupal;

import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author SALASC
 */
public class Problema04 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);

        String nombre;
        double saldo;
        int opcion;

        double deposito;
        double retiro;
        
        int cantDeposito = 0;
        int cantRetirado = 0;
        int cantConsulta = 0;

        double totalRetirado = 0;
        double totalIngresado = 0;

        double saldoFinal;

        boolean ciclo = true;

        String cadena = "";

        System.out.println("Ingrese su nombre");
        nombre = entrada.nextLine();
        cadena = String.format("%sCliente: %s\n", cadena, nombre);

        do {

            System.out.println("Ingrese su saldo");
            saldo = entrada.nextDouble();
            entrada.nextLine();
            cadena = String.format("%sSaldo inicial:%.2f\n", cadena, saldo);
            if (saldo < 0) {
                System.out.println("Ingrese saldo válido");
            }
        } while (saldo <= 0);

        do {
            System.out.println("\nOPERACIONES BANCARIAS\n"
                    + "1. Consultar saldo\n"
                    + "2. Depositar dinero\n"
                    + "3. Retirar dinero\n"
                    + "4. Finalizar operaciones\n");
            opcion = entrada.nextInt();

            switch (opcion) {
                case 1:
                    System.out.printf("Saldo disponible: %.2f\n", saldo);
                    cantConsulta = cantConsulta + 1;
                    break;
                case 2:
                    System.out.println("Ingrese el valor ha depositar: ");
                    deposito = entrada.nextInt();
                    if (deposito <= 0) {
                        System.out.println("El monto debe ser mayor a 0");
                    } else {
                        saldo = saldo + deposito;
                        cantDeposito = cantDeposito + 1;
                        totalIngresado = totalIngresado + deposito;
                    }
                    break;
                case 3:
                    System.out.println("Ingrese el valor a retirar");
                    retiro = entrada.nextDouble();
                    if (retiro < saldo) {
                        saldo = saldo - retiro;
                        totalRetirado = totalRetirado + retiro;
                        cantRetirado = cantRetirado + 1;
                    } else {
                        System.out.println("No se puede retirar un valor"
                                + " mayor al saldo");
                    }

                    break;
                case 4:
                    ciclo = false;
                    break;
                default:
                    ciclo = true;
            }

        } while (opcion != 4);
        
        System.out.printf("%s\nResumen de operación:\n\n"
                + "Número de consultas de saldo: %d\n"
                + "Número de depósitos: %d\n"
                + "Número de retiros: %d\n"
                + "Total depositado: %.2f\n"
                + "Total retirado: %.2f\n"
                + "Saldo final: %.2f\n",
                cadena, cantConsulta, cantDeposito, cantRetirado, totalIngresado,
                totalRetirado, saldo);
    }

}

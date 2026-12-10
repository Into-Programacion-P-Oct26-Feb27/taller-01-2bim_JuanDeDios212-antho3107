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
        int cantDeposito = 0;
        int cantRetirado = 0;
        int cantConsulta = 0;
        
        double totalRetirado = 0;
        
        double saldoFinal;
        

        System.out.println("Ingrese su nombre");
        nombre = entrada.nextLine();

        do {
            
            System.out.println("Ingrese su saldo");
            saldo = entrada.nextDouble();
            entrada.nextLine();
            if (saldo < 0){
                System.out.println("Ingrese saldo válido");
            }
        } while(saldo <= 0);
        
        do {
        System.out.println("OPERACIONES BANCARIAS\n"
                + "1. Consultar saldo"
                + "2. Depositar dinero"
                + "3. Retirar dinero"
                + "4. Finalizar operaciones");
        opcion = entrada.nextInt();
        
        switch (opcion){
            case 1: 
                System.out.printf("Saldo disponible: %.2f", saldo);
                cantConsulta = cantConsulta + 1;
                break;
            case 2:
                System.out.println("Ingrese el valor ha depositar: %.2f");
                deposito = entrada.nextInt();
                if(deposito <= 0){
                    System.out.println("El monto ingresado debe ser mayor a 0");
                }else{
                    saldo = saldo + deposito;
                    cantDeposito = cantDeposito + 1;
                    
                
                }
        }
        }while (opcion != 4);
    }

}

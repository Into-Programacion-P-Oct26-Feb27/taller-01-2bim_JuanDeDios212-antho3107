/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller_grupal;

/**
 *
 * @author SALASC
 */
public class Problema03 {
    public static void main(String[] args) {
        
        for (int i = 1; i <= 5; i++) {
            for (int contador = 1; contador <= i; contador++) {
                
                System.out.printf("%s", "*");
            }
            System.out.println();
            
        }
        for (int i = 1; i <= 5; i++) {
            for (int contador = 5; contador >= i; contador--) {
                
                System.out.printf("%s", "*");
            }
            System.out.println();
        }
    }
}

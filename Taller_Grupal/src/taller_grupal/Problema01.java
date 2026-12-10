/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package taller_grupal;

/**
 *
 * @author SALASC
 */
public class Problema01 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        String lista = "";
        int sumai = 0;
        int sumaj = 0;
        int sumak = 0;
        int sumal = 0;

        for (int i = 30; i >= 10; i--) {
            int n1 = i;
            int n2 = i * 2;
            int n3 = i * 3;
            int n4 = i * 4;
            
            lista = String.format("%s%d-%d-%d-%d\n", lista, n1, n2, n3, n4);

            sumai = n1 + sumai;
            sumaj = n2 + sumaj;
            sumak = n3 + sumak;
            sumal = n4 + sumal;
            }
       System.out.printf("%sTotales = %d-%d-%d-%d\n",lista, sumai, sumaj, sumak, sumal);
        }
        
    }


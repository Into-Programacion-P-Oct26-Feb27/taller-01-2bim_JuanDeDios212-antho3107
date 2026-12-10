/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller_grupal;

/**
 *
 * @author SALASC
 */
public class Problema02 {
    public static void main(String[] args) {
        
        double celcius;
        String lista = "";
        int conversion = 0;
         
        for(double f = 20; f <= 100; f += 4){
            celcius = ((5.0/9.0) * (f-32.0));
            lista = String.format("%s Operacion(%d) Fahrenheit: %.2f"
                    + "==> Celcius: %.2f\n",lista, conversion ,f ,celcius);
            conversion = conversion + 1;
        }
        System.out.println(lista);
     }
}

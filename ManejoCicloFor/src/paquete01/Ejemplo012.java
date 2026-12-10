/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete01;

/**
 *
 * @author reroes
 */
public class Ejemplo012 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int suma = 0;
        String cadenaFinal = "";
        cadenaFinal = String.format("%sCiclo con incremente de contador de 5 "
                + "en 5", cadenaFinal);            
      
        for (int i = 0; i < 10; i += 5) {
            cadenaFinal = String.format("%s\n%d", cadenaFinal, i);
            suma = suma + i;
        }
        
        cadenaFinal = String.format("%s\nCiclo con incremente de contador de 3 "
                + "en 3", cadenaFinal);           
        
        for (int i = 0; i < 10; i += 3) {
            cadenaFinal = String.format("%s\n%d", cadenaFinal, i);
            suma = suma + i;
        }
        cadenaFinal = String.format("%s\nSuma de todos los valores de i: %d", 
                cadenaFinal, suma);
     System.out.println(cadenaFinal);   
    }
    
}

package org.example;

import java.util.Scanner;

public class Ej3 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.println("Introduzca una palabra y se la devuelvo en mayúsculas:");
        String palabra = teclado.nextLine();
        palabra = mayus(palabra);
        System.out.println("La palabra " + palabra + " pasada a mayúsculas es: " + palabra);
        System.out.println("Y contiene " + vocales(palabra) + " vocales.");


    }

    public static String mayus (String palabra){

        return palabra.toUpperCase();
    }

    public static int vocales (String palabra){

        int vocales = 0;
        for (int i = 0; i < palabra.length(); i++) {
            if (palabra.charAt(i) == 'A' || palabra.charAt(i) == 'E' || palabra.charAt(i) == 'I' || palabra.charAt(i) == 'O' || palabra.charAt(i) == 'U'){
                vocales++;
            }
        }
        return vocales;
    }

}

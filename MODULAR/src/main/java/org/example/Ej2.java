package org.example;

import java.util.Scanner;

public class Ej2 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.println("¿Cuántas opciones quiere en el menú?");
        int opciones = teclado.nextInt();

        menu(opciones);



    }

    public static void menu(int opciones){

        System.out.println("*** MENÚ ***");

        for (int i = 0; i < opciones; i++) {
            System.out.println(i + 1);
        }

    }

}

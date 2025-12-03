package org.example;

import java.util.Scanner;

public class Ej1 {


    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.println("Dame un número y te doy su cubo:");
        int n = teclado.nextInt();

        n = cubo(n);

        System.out.println(n);

    }

    public static int cubo (int n){
        return n*n*n;
    }

}

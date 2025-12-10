package org.example;

import java.util.Arrays;
import java.util.Scanner;

public class EjJuez {

    static Scanner teclado;

    public static void main(String[] args) {

        teclado = new Scanner(System.in);

        int numCasos = teclado.nextInt();
        teclado.nextLine();

        for (int i = 0; i < numCasos; i++)
            casoDePrueba();
    }

    public static void casoDePrueba() {

        String pixeles = teclado.nextLine();
        String anchoYalto[] = pixeles.split(" ");

        int ancho = Integer.parseInt(anchoYalto[0]);
        int alto = Integer.parseInt(anchoYalto[1]);

        String[][] simetria = new String[alto][ancho];

        boolean filaOK = false;

        for (int i = 0; i < alto; i++) {
            String fila = teclado.nextLine();
            String filaArray[] = fila.split("");

            for (int j = 0; j < ancho; j++) {
                simetria[i][j] = filaArray[j];
                for (int k = 0; k < ancho/2; k++) {

                    if (filaArray[j] == filaArray[filaArray.length - 1 - j]) {
                        filaOK = true;
                    } else {
                        filaOK = false;
                    }
                    if (!filaOK) {
                        System.out.println("TRAMPOSO");
                        break;
                    }
                }
            }
        }






        for (String[] celda : simetria){
            System.out.println(Arrays.toString(celda));
        }


    }
}



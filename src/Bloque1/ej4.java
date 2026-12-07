package Bloque1;

import java.util.Scanner;

public class ej4 {
    public static void main(String[] args) {
        Scanner k = new Scanner(System.in);
        System.out.println("escribe un numero");
        int num = k.nextInt();
        mostrarTabla(num);
    }
    public static void mostrarTabla(int numero){
        for (int j = 1; j < 11; j++) {
            System.out.println(j+" * "+numero+" = "+j*numero);
        }
    }
}

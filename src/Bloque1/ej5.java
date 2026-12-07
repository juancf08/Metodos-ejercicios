package Bloque1;

import java.util.Scanner;

public class ej5 {
    public static void main(String[] args) {
        Scanner k = new Scanner(System.in);
        System.out.println("escribe un numero");
        int num = k.nextInt();
        System.out.println(calcularDoble(num));
    }
    public static int calcularDoble(int numero){
        return 2*numero;
    }
}

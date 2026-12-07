package Bloque1;

import java.util.Scanner;

public class ej7 {
    public static void main(String[] args) {
        Scanner k = new Scanner(System.in);
        System.out.println("Escribe un numero para que te digan si es par o impar");
        int num = k.nextInt();
        if(esPar(num)){
            System.out.println("es par");
        }else{
            System.out.println("es impar");
        }

    }
    public static boolean esPar(int numero){
        if(numero%2==0){
            return true;
        }else{
            return false;
        }

    }
}

package Bloque1;

import java.util.Scanner;

public class ej6 {
    public static void main(String[] args) {
        Scanner k = new Scanner(System.in);
        System.out.println("escribe dos numeros para comparar y decir quien es mayor");
        int[] num = new int[6];
        for (int i = 0; i < 6; i++) {
            num[i]=k.nextInt();
        }
        for (int i = 0; i < 6; i=i+2) {
            System.out.println(obtenerMayor(num[i],num[i+1]));
        }

    }

    public static int obtenerMayor(int a, int b) {

        if(a<b){
            return b;
        }else{
            return a;
        }
    }
}

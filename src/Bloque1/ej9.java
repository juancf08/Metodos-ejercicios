package Bloque1;

import java.util.Scanner;

public class ej9 {
    public static void main(String[] args){
        Scanner k = new Scanner(System.in);
        System.out.println("Escribe la cantidad de numeros que quieres sumar");
        int num = k.nextInt();
        k.nextLine();
        int[] nums=new int[num];
        System.out.println("Escriba los numeros que quiere que se sumen");
        for (int i = 0; i < num; i++) {
            nums[i]=k.nextInt();
        }
        System.out.println(sumarArray(nums));

    }
    public static int sumarArray(int[] nums){
        int suma = 0;
        for (int i = 0; i < nums.length; i++) {
            suma+=nums[i];

        }
        return suma;
    }
}

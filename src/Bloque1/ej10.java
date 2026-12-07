package Bloque1;

import java.util.Scanner;

public class ej10 {
    public static void main(String[] args) {
        Scanner k = new Scanner(System.in);
        System.out.println("escribe los valores para que los numeros se dupliquen y aparezcan por pantalla ");
        int[] nums = new int[5];
        for (int i = 0; i < nums.length; i++) {
            nums[i]=k.nextInt();
        }
        duplicarValores(nums);
        System.out.println("Estos son los valores:");
        for (int i = 0; i < nums.length; i++) {
            System.out.println(nums[i]);
        }

    }
    public static void duplicarValores(int[] nums){
        for (int i = 0; i < nums.length; i++) {
            nums[i]=nums[i]*2;
        }
    }
}

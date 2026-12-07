package Bloque1;

import java.util.Scanner;

public class ej8 {
    public static void main(String[] args) {
        Scanner k = new Scanner(System.in);
        System.out.println("Escribe una palabra para que el sistema cunete la cantidad de vocales qu epresenta la palabra");
        String palabra=k.nextLine();
        System.out.println(contarVocales(palabra));
    }
    public static int contarVocales(String palabra){
        int vocales=0;
        for (int i = 0;i<palabra.length();i++){
            char c = palabra.charAt(i);
            if("aeiouAEIOU".indexOf(c)!=-1){
                vocales++;
            }
        }
        return vocales;
    }
}

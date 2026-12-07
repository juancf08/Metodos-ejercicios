package Bloque1;

import java.util.Scanner;

public class Ej3 {
    public static void main(String[] args) {
        Scanner  k = new Scanner(System.in);
        System.out.println("escribe tres nombres");
        String[] nombre = new String[3];
        for (int i = 0; i < 3; i++) {
            nombre[i]=k.nextLine();
        }
        for (int i = 0; i < 3; i++) {
            saludo(nombre[i]);
        }

    }
    public static void saludo(String nombre){
            System.out.println("hola amigo, tu nombre es "+nombre);
    }
}

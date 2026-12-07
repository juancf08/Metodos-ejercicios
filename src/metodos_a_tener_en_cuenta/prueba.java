package metodos_a_tener_en_cuenta;

import java.util.Scanner;

public class prueba {
    public static void main(String[] args){
        Scanner k = new Scanner(System.in);
        System.out.println("escribe negro");
        String Padre = ClaseDePrueba.papa(k);
        System.out.println(Padre);
    }
}

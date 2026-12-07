package metodos_a_tener_en_cuenta;

import java.util.Scanner;

public class ClaseDePrueba {
    public static String papa(Scanner k){
        String papa=k.nextLine();
        if(papa.equals("negro")){
            papa = "si";
        }else{
            papa="no";
        }
        return papa ;
    }
}

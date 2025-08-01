package pye008;

import java.util.HashMap;

public class Hashmappye {
    public static void main(String[] args) {
        HashMap<String,String> paises = new HashMap<>();
        paises.put("Peru", "Lima");
        System.out.println(paises);
        paises.put("Chile", "Santiago");
        System.out.println(paises);
        paises.put("Peru", "Arequipa");
        System.out.println(paises);
        System.out.println(paises.get( 0));
    }
    
}

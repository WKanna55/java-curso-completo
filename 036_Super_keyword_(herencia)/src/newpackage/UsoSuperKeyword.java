package newpackage;
public class UsoSuperKeyword {
    public static void main(String[] args) {
        // super =  palabra clave se refiere a la superclase (padre) de un objeto
        //          muy similar a la palabra clave "this"
        // ojo: para mandar paramentros se usaria  super asi: "super(args); "
        // en cambio para devolver metodos, asi: "super.metodo() "
        
        Hero hero1 = new Hero("Batman", 42, "$$$");
        Hero hero2 = new Hero("Superman", 43, "Everything");
        
        System.out.println(hero1.name);
        System.out.println(hero1.age);
        System.out.println(hero1.power);
        
        System.out.println(hero2.toString());
        
    }
    
}

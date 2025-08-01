package pkg079_clasesinternasenclases;
public class Main {
    public static void main(String[] args) {
        /*  clase interna(inner class) = Una clase dentro de otra clase.
            útil si una clase debe tener un alcance limitado.
            normalmente privado, pero no necesario
            ayuda a agrupar clases que van juntas
            extremadamente útil para los oyentes de eventos específicos
            precursor de clases internas anónimas
        */
        
        Externo fuera = new Externo(); // objeto "Externo" instanciado
        // como se instanciará un objeto interno de una clase externa...
        
        Externo.Interno dentro = fuera.new Interno();
        
        System.out.println(fuera.x + dentro.y);
        //Usar los atributos de la clase Externo e Interno
        
        dentro.Saludo();
        //llamar metodo que hace uso de atributos tanto de la clase Externo como Interno

    }
    
}

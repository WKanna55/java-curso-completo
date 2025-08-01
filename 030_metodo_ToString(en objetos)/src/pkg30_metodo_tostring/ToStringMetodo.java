package pkg30_metodo_tostring;
public class ToStringMetodo {
    public static void main(String[] args) {
        // toString() = método especial que heredan todos los objetos,
        //    que devuelve una cadena que "representa textualmente" un objeto.
        //    se puede usar tanto implícita como explícitamente
        
        Car car = new Car();
  
  
        System.out.println(car.toString());
  
        // or
  
        System.out.println(car);
        
    }
    
}

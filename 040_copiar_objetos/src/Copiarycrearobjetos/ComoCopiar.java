package Copiarycrearobjetos;
public class ComoCopiar {
    public static void main(String[] args) {
        Car car1 = new Car("Chevrolet","Camaro",2021);
        
        //copiar atributos de un objeto a otro sin afectar el espacio en memoria
        //Car car2 = new Car("Ford","Mustang",2022);
	//car2.copy(car1);
        
        //Crear un objeto con espacio en memoria dif. pero con los mismos atributos que otro objeto
	Car car2 = new Car(car1);
        
        //lo que se ve aca en comentarios es un error comun que se puede cometer
        //ya que lo que hacemos aqui es eliminar el espacio en memoria que ocupa "car2"
        // y solo asignamos un nombre extra a "car1" para que sea llamado tambien "car2"
        
        // car2 = car1;
		
	System.out.println(car1);
	System.out.println(car2);
	System.out.println();
	System.out.println(car1.getMake());
	System.out.println(car1.getModel());
	System.out.println(car1.getYear());
	System.out.println();
	System.out.println(car2.getMake());
	System.out.println(car2.getModel());
	System.out.println(car2.getYear());	
    }
    
}

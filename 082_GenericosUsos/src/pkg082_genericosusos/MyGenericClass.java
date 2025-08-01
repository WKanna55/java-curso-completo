package pkg082_genericosusos;
                         // <T,V> sin limites de tipos de datos
public class MyGenericClass <Thing extends Number, Thing2 extends Number>{
    //en este ejemplo se aplica tipos de datos acotados por lo que solo aceptará numeros
    Thing x;
    Thing2 y;

    MyGenericClass(Thing x, Thing2 y){
       	this.x = x;
	this.y = y;
    }

    public Thing2 getValue() {
	return y;
    }
    
}

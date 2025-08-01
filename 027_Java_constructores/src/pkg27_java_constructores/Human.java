package pkg27_java_constructores;
public class Human {
    
    String name;
    int age;
    double weight;
    //creamos el constructor con la siguiente sintaxis: Human(){}
    //donde en los parentesis  pondremos los argumentos 
    //y llaves el codigo de asignamiento a los atributos
    Human(String name, int age, double weight){
        this.name = name;       // name = name      -> queremos asignar estos parametros a los atributos del objeto
        this.age = age;         // age = age        -> pero si lo hacemos asi no asigna nada
        this.weight = weight;   // weight = weight  -> para ello se usa la palabra clave "this." refiriendose al objeto
        //explicado: ej this.name hace referencia al atributo String name,
        //mientras que solo "name" hace referencia al parametro que le asignamos tambien String name
    }
    
    // surge la pregunta:  ¿Como llamo a estos atributos que asigne con un constructor a mis metodos?
    // la  respuesta corta es usando la palabra clave "this." y el atributo
    void eat(){
        System.out.println(this.name + " is eating");
    }
    void drink(){
        System.out.println(this.name + " is drinking *burp*");
    }
    
}

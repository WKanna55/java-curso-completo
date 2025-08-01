package pkg30_metodo_tostring;
public class Car {
    String make = "Ford";
    String model = "Mustang";
    String color = "red";
    int year = 2021;
    
    //añadimos al metodo ya existente toString() una funcion aparte,
    //envez de mostrar en string el objeto en la memoria, lo hara con lo escribamos aca, ejemplo:
    public String toString() {
  
        return make +"\n"+model+"\n"+color+"\n"+year;
  
    } 
    
}
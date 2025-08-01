package paquete;
public class Car {
    
    private String make;
    private String model;
    private int year;
    
    /*
    Car(String make, String model, int year){
        this.make = make;
        this.model = model;
        this.year = year;
    }
    */
    
    // cuando aplicamos "setters" se cambia el constructor de la siguiente manera
    //  dado que los setters contienen el keyword "this.variable = atributo"
    Car(String make, String model, int year){
        setMake(make);
        setModel(model);
        setYear(year);
    }
    
    public String getMake(){
        return make;
    }
    
    public String getModel(){
        return model;
    }
    
    public int getYear(){
        return year;
    }
    
    public void setMake(String make){
        this.make = make;
    }
    
    public void setModel(String model){
        this.model = model;
    }
    
    public void setYear(int year){
        this.year = year;
    }
    
}

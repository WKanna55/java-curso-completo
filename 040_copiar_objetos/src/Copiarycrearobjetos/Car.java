package Copiarycrearobjetos;
public  class Car {
    private String make;
    private String model;
    private int year;
	
    Car(String make,String model,int year){
        this.setMake(make);
        this.setModel(model);
        this.setYear(year);
    }
    
    //para crear un objeto con los mismos atributos de otro se aplica este constructor
    //sobrecargado
    Car(Car x){
	this.copy(x);
    }
	
    public String getMake() {
	return make;
    }
	
    public String getModel() {
	return model;
    }
	
    public int getYear() {
        return year;
    }
	
    public void setMake(String make) {
        this.make = make;
    }
	
    public void setModel(String model) {
	this.model = model;
    }
	
    public void setYear(int year) {
	this.year = year;
    }
	
    // Este seria el metodo para copiar atributos de otro objeto sin alterar el espacio
    // en memoria de los objetos
    public void copy(Car x) {
	this.setMake(x.getMake());
	this.setModel(x.getModel());
	this.setYear(x.getYear());
    }
    
}

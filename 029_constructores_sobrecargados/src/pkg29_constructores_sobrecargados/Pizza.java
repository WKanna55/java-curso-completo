package pkg29_constructores_sobrecargados;
public class Pizza {
    //constructores sobrecargados tienen el mismo nombre pero diferentes parametros, ejemplo:
    String bread;
    String sauce;
    String cheese;
    String topping;
    
    Pizza(){
        
    }
    
    Pizza(String bread){
        this.bread = bread;
    }
    
    Pizza(String bread, String sauce){
        this.bread = bread;
        this.sauce = sauce;
    }
    
    Pizza(String bread, String sauce, String cheese){
        this.bread = bread;
        this.sauce = sauce;
        this.cheese =  cheese;
    }
    
    Pizza(String bread, String sauce, String cheese, String topping){
        this.bread = bread;
        this.sauce = sauce;
        this.cheese =  cheese;
        this.topping = topping;
    }
    
}

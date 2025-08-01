package pkg29_constructores_sobrecargados;
public class ConstructoresSobrecargados {
    public static void main(String[] args) {
        Pizza pizza = new Pizza("thicc crust","tomato","mozzerella","pepperoni");
        //Pizza pizza = new Pizza("thicc crust","tomato","mozzerella");
        //Pizza pizza = new Pizza("thicc crust","tomato");
        //Pizza pizza = new Pizza("thicc crust");
        //Pizza pizza = new Pizza();
		
	System.out.println("Here are the ingredients of your pizza: ");
	System.out.println(pizza.bread);
	System.out.println(pizza.sauce);
	System.out.println(pizza.cheese);
	System.out.println(pizza.topping);
    }
    
}

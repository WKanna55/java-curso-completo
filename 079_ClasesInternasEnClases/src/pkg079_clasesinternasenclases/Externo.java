package pkg079_clasesinternasenclases;
public class Externo {
    String x = "Hello ";
    public class Interno{
        String y = "World!";
        
        public void Saludo(){
            System.out.println(x + y);
        }
    }
}

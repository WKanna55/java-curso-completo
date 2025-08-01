package pye003;
public class Pye003 {
    public static void main(String[] args) {
        char[] cd = new char[26];
        char [] cf = {'A', 'L', 'U', 'a'};
        
        cf[cf.length-1] = 'A';
        
        System.out.println(cf[3]);
        
        for (int i = 0; i < cd.length;){
            cd[i++] = (char) ((char) 'A' + i);
        }
        
        
        for (int j = 0; j < cd.length; j++){
            System.out.print(cd[j]);
            
        }
        
        System.out.println();
        
        char cad[] = {'L', 'u', 'p', 'i','a','n','a'};
        System.out.println(cad);
        
        String pd = "Felicidad";
        System.out.println(pd);
        
    }
    
}

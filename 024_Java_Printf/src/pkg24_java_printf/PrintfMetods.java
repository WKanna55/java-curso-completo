package pkg24_java_printf;
public class PrintfMetods {
    public static void main(String[] args) {
        // printf() = un método opcional para controlar, formatear y mostrar texto en la ventana de la consola
        //            dos argumentos = cadena de formato + (objeto/variable/valor)
        //            % [banderas] [precisión] [ancho] [carácter de conversión]
				
	boolean myBoolean = true;
	char myChar = '@';
	String myString = "Bro";
	int myInt = 50;
	double myDouble = 1000;
			
	// [conversion-character]
	//System.out.printf("%b",myBoolean);
	//System.out.printf("%c",myChar);
	//System.out.printf("%s",myString);
	//System.out.printf("%d",myInt);
	//System.out.printf("%f",myDouble);
		
	//[width]
	// minimum number of characters to be written as output
        //[ancho]
        // número mínimo de caracteres que se escribirán como salida
	//System.out.printf("Hello %10s",myString);
                
		
	//[precision]
	// sets number of digits of precision when outputting floating-point values
        //[precisión]
        //establece el número de dígitos de precisión al generar valores de coma flotante
	//System.out.printf("You have this much money %.1f",myDouble);
		
	// [flags]
	// adds an effect to output based on the flag added to format specifier
	// - : left-justify
	// + : output a plus ( + ) or minus ( - ) sign for a numeric value
	// 0 : numeric values are zero-padded
	// , : comma grouping separator if numbers > 1000
        //[banderas]
        //agrega un efecto a la salida basado en la bandera agregada al especificador de formato
        //- : justificado a la izquierda
        //+: muestra un signo más (+) o menos (-) para un valor numérico
        //0: los valores numéricos se rellenan con ceros
        //, : separador de agrupación de comas si los números > 1000
		
	//System.out.printf("You have this much money %,f",myDouble);
    }
    
}

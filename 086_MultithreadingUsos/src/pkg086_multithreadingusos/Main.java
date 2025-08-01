package pkg086_multithreadingusos;
public class Main {
    public static void main(String[] args) throws InterruptedException {
        /*multithreading(multihilo)(multiproceso?):
          Proceso de ejecutar varios hilos(subprocesos?) simultáneamente
          Ayuda a la máxima utilización de la CPU.
          Los hilos son independientes, no afectan la ejecución de otros hilos.
          Una excepción en un hilo no interrumpirá otros hilos.
          Útil para servir a múltiples clientes, juegos multijugador u otra tarea independiente entre sí.
        */
        
        MyThread thread1 = new MyThread();
            //manera 1 de crear un hilo: con subclases
        
        // preferible crear el thread con la interface runnable por la herencia
        // dado que es una interfaz se puede implementar una o más, mientras que
        // en una clase no puede extender más de uno
        MyRunnable runnable1 = new MyRunnable();
            //manera 2 de crear un hilo: con interface Runnable y pasar la instancia como argumento a Thread()
        Thread thread2 = new Thread(runnable1);
            //manera 2 de crear un hilo: con interface Runnable y pasar la instancia como argumento a Thread()
        
        // si los threads son declarados como daemon el programa finaliza inmediantamente
        // esto poeque el JVM finaliza todos los hilos de usuario(hilos no daemon)
        thread1.setDaemon(true);
        thread2.setDaemon(true);
            
        thread1.start();
        //thread1.join(); // espera que muera un hilo para que comience otro
        //thread1.join(3000); 
            // espera que acabe el delay(3000 ms o 3 segundos) del primer hilo 
            // para que comience otro.
            // El subproceso de llamada (ex.main) espera hasta que el subproceso 
            // especificado muera o durante x milisegundos.
        thread2.start();
        
        //System.out.println(1/0);
            //si causamos esta excepcion los demas hilos no se ven afectados
            
    }
}

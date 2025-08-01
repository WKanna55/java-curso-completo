package pkg085_threadshilosusos;
public class Main {
    public static void main(String[] args) {
        /*
            hilo(thread): 
            -Un hilo de ejecución en un programa (algo así como una CPU virtual).
            -La JVM permite que una aplicación tenga múltiples subprocesos
                ejecutándose simultáneamente.
            -Cada hilo puede ejecutar partes de su código en paralelo con el hilo principal.
            -Cada hilo tiene una prioridad.
            -Los subprocesos con mayor prioridad se ejecutan con preferencia en
                comparación con los subprocesos con menor prioridad.
    
            -La máquina virtual de Java continúa ejecutando subprocesos hasta
                que ocurra cualquiera de los siguientes:
        
                1. Se ha llamado al método de salida de la clase Runtime
                2. Todos los hilos de usuarios han muerto
    
            -Cuando se inicia una JVM, hay un hilo que llama al método principal.
            -Este hilo se llama "main"
    
            -El subproceso Daemon es un subproceso de baja prioridad que se ejecuta
                en segundo plano para realizar tareas como la recolección de basura.
            -JVM finaliza cuando todos los subprocesos de usuario(subprocesos que
                no son daemon) finalizan su ejecución
        */
        
        
        //System.out.println(Thread.activeCount()); 
            //cuenta cuantos hilos estan activos
    	
    	//Thread.currentThread().setName("MAIN");
            //cambia el nombre del hilo actual
            
    	//System.out.println(Thread.currentThread().getName());
            //obtiene el nombre del hilo
    	
    	//Thread.currentThread().setPriority(10);
            //establece la prioridad del hilo, siendo 1 el menos prioritario y 10 el más
    	//System.out.println(Thread.currentThread().getPriority());
            //obtiene la prioridad del hilo
    	
    	//System.out.println(Thread.currentThread().isAlive());
            //obtiene si un thread esta activo o no
    	
        /* //Ejecutar el hilo cada 1 segundo
    	for(int i =3;i>0;i--) {
            System.out.println(i);
            Thread.sleep(1000); //inactiva el hilo por 1 segundo
    	}
    	System.out.println("You are done!");
    	*/
    	
    	MyThread thread2 = new MyThread();
            //creacion de un nuevo hilo mediante clases hijas
    	
    	//thread2.setDaemon(true);
            //convertir el hilo en "Daemon"
    	System.out.println(thread2.isDaemon());
            // obtener si el hilo es daemon o no
    	
    	thread2.start();
            // iniciar el hilo, el metodo .run() ejectua el hilo más no lo inicia
    	
    	System.out.println(thread2.isAlive());
            //obtiene si el hilo esta activo o no
    	
    	thread2.setName("2nd thread");
            // nombrar al gilo selecionado
    	System.out.println(thread2.getName());
            //obtener el nombre del hilo
    	
    	thread2.setPriority(1);
            //establecer prioridad
    	System.out.println(thread2.getPriority());
            //obtener la prioridad del hilo seleccionado
    	
    	System.out.println(Thread.activeCount());
            //Contar cuantos hilos estan activos
    }
}

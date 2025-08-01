package pkg085_threadshilosusos;
public class MyThread extends Thread{
    // creacion de un hilo mediante clases hijas y su instanciacion en el main
    @Override
    public void run(){
        if(this.isDaemon()) { // si es un hilo "Daemon"
            System.out.println("This is a daemon thread that is running");
	}
	else { // si no es un hilo "Daemon"
            System.out.println("This is a user thread that is running");
	}
    }
}

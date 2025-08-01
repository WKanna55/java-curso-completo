package pkg086_multithreadingusos;
public class MyThread extends Thread {
    // creacion de hilo mediante una subclase como la siguiente
    @Override
    public void run(){
        for(int i = 10; i > 0; i--){
            try {
                System.out.println("Hilo #1: " + i);
                Thread.sleep(1000);
            } catch (InterruptedException ex) {
                ex.printStackTrace();
            }
            //System.out.println(1/0);
                //si causamos esta excepcion los demas hilos no se ven afectados
        }
        System.out.println("Hilo #1 ha terminado");
    }
}

package pkg086_multithreadingusos;
public class MyRunnable implements Runnable{
    // segunda manera de crear un hilo, usando la interface Runnable
    // preferida por dejar libre la henrencia ("extends") para esta clase
    @Override
    public void run() {
        for(int i = 0; i < 10; i++){
            try {
                System.out.println("Hilo #2: " + i);
                Thread.sleep(1000);
            } catch (InterruptedException ex) {
                ex.printStackTrace();
            }
        }
        System.out.println("Hilo #2 ha terminado");
    }
}

package pkg084_timertaskuso;

import java.util.Calendar;
import java.util.Timer;
import java.util.TimerTask;

public class Main {
    public static void main(String[] args) {
        // Temporizador(Timer) = Una instalación para hilos para programar tareas
        // para ejecución futura en un subproceso en segundo plano
        
        // TimerTask = Una tarea que se puede programar para una sola vez
        // o ejecución repetida por un Timer
        
        Timer timer = new Timer();
        TimerTask task = new TimerTask() {
            int contador = 10;
            @Override
            public void run() { // clase anonima, tambien se puede hacer con lamba
                if (contador>0) {
                    System.out.println(contador + " segundos");
                    contador--;
                }else{
                    System.out.println("FELIZ AÑO NUEVO");
                    timer.cancel();
                }
            }
        };
        Calendar date = Calendar.getInstance();
        date.set(Calendar.YEAR, 2023);
        date.set(Calendar.MONTH, Calendar.JULY);
        date.set( Calendar.DAY_OF_MONTH, 25);
        date.set( Calendar.HOUR_OF_DAY, 6);
        date.set( Calendar.MINUTE, 20);
        date.set( Calendar.SECOND, 0);
        date.set( Calendar.MILLISECOND, 0);
        
        //timer.schedule(task, 3000); //tarea con milisegundos y termina, sin iterar solo ejecuta la tarea
        //timer.schedule(task, date.getTime()); // tarea anterior con fechas
        timer.schedule(task, 0, 1000); //iterar una tarea con un inicio y su demora
        //timer.schedule(task, date.getTime(), 1000); // con una fecha
    }
}

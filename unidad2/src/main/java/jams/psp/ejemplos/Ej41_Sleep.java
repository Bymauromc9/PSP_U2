package jams.psp.ejemplos;

class MiHilo41 implements Runnable {
    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("Hilo en ejecución: " + i);
            try {
                Thread.sleep(1000);  // Pausar por 1 segundo
            } catch (InterruptedException e) {
                System.out.println("El hilo fue interrumpido.");
            }
        }
    }
}

public class Ej41_Sleep {
    public static void main(String[] args) {
        Thread hilo = new Thread(new MiHilo41());
        hilo.start();
    }
}
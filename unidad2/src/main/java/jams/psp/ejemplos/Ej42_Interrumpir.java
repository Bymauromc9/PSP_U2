package jams.psp.ejemplos;

class MiHilo42 implements Runnable { 
    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            if (Thread.currentThread().isInterrupted()) {
                System.out.println("El hilo fue interrumpido, deteniendo la ejecución.");
                break;  // Terminar la ejecución del hilo de forma segura
            }
            System.out.println("Hilo en ejecución: " + i);
            try {
                Thread.sleep(500);  // Pausar por 0.5 segundos
            } catch (InterruptedException e) {
                System.out.println("El hilo fue interrumpido mientras dormía.");
                break;  // Interrupción durante el sueño, terminar el hilo
            }
        }
    } 
}

public class Ej42_Interrumpir {
    public static void main(String[] args) throws InterruptedException {
        Thread hilo = new Thread(new MiHilo42());
        hilo.start();
        Thread.sleep(2000);  // Pausar el hilo principal por 2 segundos
        hilo.interrupt();    // Interrumpir el hilo después de 2 segundos
    }
}
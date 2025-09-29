package jams.psp.ejemplos;

class MiHilo43 implements Runnable {
    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("Hilo en ejecución: " + i);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Hilo interrumpido.");
            }
        }
    }
}

public class Ej43_Join {
    public static void main(String[] args) throws InterruptedException {
        Thread hilo1 = new Thread(new MiHilo43());
        hilo1.start();
        
        // Esperar a que el hilo termine antes de continuar
        hilo1.join();
        
        System.out.println("El hilo ha terminado. Continuando la ejecución principal.");
    }
}

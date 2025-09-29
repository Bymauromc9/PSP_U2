package jams.psp.ejemplos;

class MiHilo extends Thread {
    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("Hilo en ejecución: " + i);
            try {
                Thread.sleep(1000);  // Pausar el hilo durante 1 segundo
            } catch (InterruptedException e) {
                System.out.println("Hilo interrumpido.");
            }
        }
    }
}

public class Ej32_ExtenderThread {
    public static void main(String[] args) {
        // Crear una instancia de MiHilo
        MiHilo hilo = new MiHilo();

        // Iniciar el hilo
        hilo.start();

        System.out.println("Hilo principal en ejecución.");
    }
}
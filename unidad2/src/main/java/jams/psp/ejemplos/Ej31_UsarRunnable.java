package jams.psp.ejemplos;

class MiTarea implements Runnable {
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

public class Ej31_UsarRunnable {
    public static void main(String[] args) {
        // Crear una instancia de la clase que implementa Runnable
        MiTarea tarea = new MiTarea();

        // Crear un objeto Thread y pasarle la instancia de MiTarea
        Thread hilo = new Thread(tarea);

        // Iniciar el hilo
        hilo.start();

        System.out.println("Hilo principal en ejecución.");
    }
}
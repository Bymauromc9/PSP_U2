package jams.psp.ejemplos.Ejemplos;

public class ControlHilosEjemplos3 {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("\n--- EJEMPLO 3: INTERRUPT, PRIORITY ---");
        
        Runnable tareaInterrumpible = () -> {
            try {
                System.out.println("INTERRUPTIBLE: Iniciado con prioridad " + 
                                   Thread.currentThread().getPriority());
                // El hilo dormirá 10 segundos
                Thread.sleep(10000); 
                System.out.println("INTERRUPTIBLE: Desperté de forma natural.");
            } catch (InterruptedException e) {
                // Se lanza InterruptedException cuando se interrumpe un sleep/wait/join
                System.out.println("INTERRUPTIBLE: ¡Fui interrumpido! Terminando prematuramente.");
                // Restablece la bandera de interrupción
                Thread.currentThread().interrupt(); 
            }
        };

        Thread hiloPrioritario = new Thread(tareaInterrumpible, "Prioritario");
        
        // setPriority(): Establece la prioridad (entre Thread.MIN_PRIORITY=1 y Thread.MAX_PRIORITY=10)
        hiloPrioritario.setPriority(Thread.MAX_PRIORITY); // Le damos la máxima prioridad
        hiloPrioritario.start();

        // Pausa en el hilo principal
        Thread.sleep(2000); 

        // interrupt(): Interrumpe el hilo de alta prioridad
        System.out.println("MAIN: Interrumpiendo al hilo prioritario después de 2 segundos.");
        hiloPrioritario.interrupt();

        // Esperar a que el hilo interrumpido termine
        hiloPrioritario.join(); 
        System.out.println("-----------------------------------------------");
    }
}
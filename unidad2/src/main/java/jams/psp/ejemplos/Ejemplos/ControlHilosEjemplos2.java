package jams.psp.ejemplos.Ejemplos;

public class ControlHilosEjemplos2 {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("\n--- EJEMPLO 2: SLEEP, JOIN, ISALIVE ---");
        
        // Tarea que simula un trabajo largo (3 segundos)
        Runnable tareaLarga = () -> {
            try {
                System.out.println("Worker: Hilo de trabajo inicia su labor (3 segundos)...");
                // sleep(long millis): Pausa la ejecución del hilo de trabajo.
                Thread.sleep(3000); 
                System.out.println("Worker: Trabajo completado.");
            } catch (InterruptedException e) {
                System.out.println("Worker: Fui interrumpido mientras dormía.");
                Thread.currentThread().interrupt();
            }
        };

        Thread trabajador = new Thread(tareaLarga, "Trabajador-Largo");
        trabajador.start();

        // isAlive(): Comprueba si el hilo ha empezado y aún no ha terminado
        while (trabajador.isAlive()) {
            System.out.println("MAIN: El trabajador aún está vivo, esperando...");
            // Usamos sleep en el hilo principal solo para no sobrecargar la CPU mientras chequeamos
            Thread.sleep(500); 
        }
        
        // join(): El hilo principal espera a que 'trabajador' finalice
        // trabajador.join(); // Descomentar esto forzaría al main a esperar justo aquí

        System.out.println("MAIN: El trabajador ha terminado su ejecución.");
        System.out.println("-----------------------------------------------");
    }
}

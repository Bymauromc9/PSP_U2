package jams.psp.ejemplos.Ejemplos;

// 1. Clase que define el código a ejecutar en el hilo
class TareaHilos implements Runnable {
    private String nombreTarea;

    public TareaHilos(String nombre) {
        this.nombreTarea = nombre;
    }

    @Override
    public void run() {
        // Código que se ejecuta en el nuevo hilo
        System.out.println("✅ INICIO HILO: Tarea '" + nombreTarea + 
                           "' ejecutándose.");
        System.out.println("   ID del Hilo: " + Thread.currentThread().threadId());
        System.out.println("   Nombre del Hilo: " + Thread.currentThread().getName());
        
        // Simular trabajo
        try {
            Thread.sleep(500); 
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        System.out.println("❌ FIN HILO: Tarea '" + nombreTarea + "' terminada.");
    }
}

// 2. Clase principal para controlar
public class ControlHilosEjemplos {
    public static void main(String[] args) {
        System.out.println("--- EJEMPLO 1: START, RUN, ID, NAME ---");
        
        // Crear la tarea
        TareaHilos tarea = new TareaHilos("Procesamiento de Datos");
        
        // Crear el hilo
        Thread hilo1 = new Thread(tarea);
        
        // Establecer un nombre explícito (setName)
        hilo1.setName("Hilo-Personalizado-1");
        
        // Iniciar el hilo (start)
        hilo1.start();
        
        
        // ¡Advertencia! Si llamamos a run() directamente:
        // tarea.run(); // Esto ejecutaría el código en el Hilo Principal (main), ¡NO en un hilo nuevo!
        
        System.out.println("HILO PRINCIPAL: El hilo secundario ha sido lanzado.");
        System.out.println("--------------------------------------------------");
    }
}

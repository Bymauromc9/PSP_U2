package jams.psp.ejemplos;

class Recurso {
    private String nombre;

    public Recurso(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
}

public class Ej54_Deadlock {
    private static final Recurso recursoA = new Recurso("Recurso A");
    private static final Recurso recursoB = new Recurso("Recurso B");

    public static void main(String[] args) {
        Thread hilo1 = new Thread(() -> {
            synchronized (recursoA) {
                System.out.println("Hilo 1: Bloqueó " + recursoA.getNombre());

                try { Thread.sleep(100); } catch (InterruptedException e) {}

                System.out.println("Hilo 1: Intentando bloquear " + recursoB.getNombre());
                synchronized (recursoB) {
                    System.out.println("Hilo 1: Bloqueó " + recursoB.getNombre());
                }
            }
        });
        Thread hilo2 = new Thread(() -> {
            synchronized (recursoB) {
                System.out.println("Hilo 2: Bloqueó " + recursoB.getNombre());

                try { Thread.sleep(100); } catch (InterruptedException e) {}

                System.out.println("Hilo 2: Intentando bloquear " + recursoA.getNombre());
                synchronized (recursoA) {
                    System.out.println("Hilo 2: Bloqueó " + recursoA.getNombre());
                }
            }
        });

        hilo1.start();
        hilo2.start();
    }
}
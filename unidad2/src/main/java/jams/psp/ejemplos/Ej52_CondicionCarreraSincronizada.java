package jams.psp.ejemplos;

class Contador52 {
    private int cuenta = 0;

    synchronized public void incrementar() {
        cuenta++;
    }

    public int getCuenta() {
        return cuenta;
    }
}

public class Ej52_CondicionCarreraSincronizada {
    public static void main(String[] args) throws InterruptedException {
        Contador52 contador = new Contador52();

        Thread hilo1 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                contador.incrementar();
            }
        });

        Thread hilo2 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                contador.incrementar();
            }
        });

        hilo1.start();
        hilo2.start();
        hilo1.join();
        hilo2.join();

        System.out.println("Cuenta final: " + contador.getCuenta());
    }
}
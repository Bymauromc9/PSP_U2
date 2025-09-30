package jams.psp.ejemplos;

import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.Lock;

class Contador53 {
    private int cuenta = 0;
    private Lock lock = new ReentrantLock();

    public void incrementar() {
        lock.lock();
        try {
            cuenta++;
        } finally {
            lock.unlock();
        }
    }

    public int getCuenta() {
        lock.lock();
        try {
            return cuenta;
        } finally {
            lock.unlock();
        }
    }
}

public class Ej53_CondicionCarreraLock {
    public static void main(String[] args) throws InterruptedException {
        Contador53 contador = new Contador53();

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
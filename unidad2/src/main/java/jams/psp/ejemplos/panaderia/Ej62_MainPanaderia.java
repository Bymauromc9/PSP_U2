package jams.psp.ejemplos.panaderia;

public class Ej62_MainPanaderia {
    public static void main(String[] args) {
        Ej62_Panaderia panaderia = new Ej62_Panaderia();
        
        // Crear un panadero
        Thread panadero = new Thread(new Ej62_Panadero(panaderia));
        
        // Crear varios clientes
        Thread cliente1 = new Thread(new Ej62_Cliente(panaderia, 1));
        Thread cliente2 = new Thread(new Ej62_Cliente(panaderia, 2));
        
        // Iniciar los hilos
        panadero.start();
        cliente1.start();
        cliente2.start();
    }
}


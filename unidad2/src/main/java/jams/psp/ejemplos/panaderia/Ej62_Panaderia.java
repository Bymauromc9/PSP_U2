package jams.psp.ejemplos.panaderia;

public class Ej62_Panaderia {
    private int panes = 0;
    private final int CAPACIDAD_MAXIMA = 5;

    // El panadero produce 1 pan
    public synchronized void hornear(){
        try{
            // Si la vitrina está llena, esperar
            while (panes>=CAPACIDAD_MAXIMA) {
                System.out.println("Vitrina llena. Panadero esperando...");
                wait();
            }
            panes++;
            System.out.println("Panadero horneo un pan. Total: "+panes);

            // Notificar a los clientes que hay pan disponible
            notify();
        }catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }
    }

    // El cliente compra un pan
    public synchronized void comprar(){
        try{
            // Si no hay panes, esperar
            while (panes==0) {
                System.out.println("No hay pan. Cliente esperando...");
                wait();
            }
            panes--;
            System.out.println("Cliente compró un pan. Total: "+panes);

            // Notificar al panadero que hay espacio
            notify();
        }catch(InterruptedException e){
            Thread.currentThread().interrupt();
        }
    }
    
}

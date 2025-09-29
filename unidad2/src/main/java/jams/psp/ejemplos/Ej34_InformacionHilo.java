package jams.psp.ejemplos;

public class Ej34_InformacionHilo {
    public static void main(String[] args) {
        Thread hiloActual=Thread.currentThread();
        System.out.println(
            "ID:"+hiloActual.threadId()
            +" Nombre:"+hiloActual.getName()
            +" Prioridad:"+hiloActual.getPriority()
            +" Estado:"+hiloActual.getState()
        );

        Thread hilo1=new Thread(()->{
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Hilo Interrumpido");
            }
        }); 
        Thread hilo2=new Thread(()->{
            Thread hiloa=Thread.currentThread();
            System.out.println(
                "ID:"+hiloa.threadId()
                +" Nombre:"+hiloa.getName()
                +" Prioridad:"+hiloa.getPriority()
                +" Estado:"+hiloa.getState()
            );
        }); 
        hilo1.setName("PrimerHilo");
        hilo1.start();
        hilo2.start();

        System.out.println(
            "ID:"+hilo1.threadId()
            +" Nombre:"+hilo1.getName()
            +" Prioridad:"+hilo1.getPriority()
            +" Estado:"+hilo1.getState()
        );

    }
}

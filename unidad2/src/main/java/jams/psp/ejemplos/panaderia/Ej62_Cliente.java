package jams.psp.ejemplos.panaderia;

public class Ej62_Cliente implements Runnable{

    private Ej62_Panaderia panaderia;
    private int id;

    public Ej62_Cliente(Ej62_Panaderia panaderia, int id){
        this.panaderia=panaderia;
        this.id=id;
    }

    @Override
    public void run() {
        for (int i = 0; i < 3; i++) {
            System.out.println("El cliente "+id+" quiere pan");
            panaderia.comprar();
            try {
                // Simular tiempo entre compras
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
    
}

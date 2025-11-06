package jams.psp.ejemplos.panaderia;

public class Ej62_Panadero implements Runnable{
    private Ej62_Panaderia panaderia;

    public Ej62_Panadero(Ej62_Panaderia panaderia){
        this.panaderia=panaderia;
    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            panaderia.hornear();
            try{
                // Simular tiempo de horneado
                Thread.sleep(1000);
            }catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
        }
    }
    
}

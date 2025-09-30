package jams.psp.ejemplos._2_Sumador;

class Acumulador4{
	long acumulador=0;

	void acumular(long l) {
		acumulador+=l;
	}
	
	public long getAcumulador() {
		return acumulador;
	}
}

class HiloSumador4 implements Runnable{
	
	long n1,n2;
	Acumulador4 acu;
	
	public HiloSumador4(long n1,long n2,Acumulador4 a) {
		this.n1=n1;
		this.n2=n2;
		this.acu=a;
	}

	@Override
	public void run() {
		for (long i=n1;i<=n2;i++) {
			acu.acumular(i);
		}
	}	
}

public class SumadorConHilos4 {
    static final int NUM_PROCESOS = Runtime.getRuntime().availableProcessors();
    //static final int NUM_PROCESOS=4;
   	static Acumulador4 suma;

    double resultado;
    public static void main(String[] args) {
		suma=new Acumulador4();

        long TInicio, TFin, tiempo;
        TInicio = System.currentTimeMillis();

        long n1 = Long.parseLong(args[0]);
        long n2 = Long.parseLong(args[1]);
        long rangoTotal = n2 - n1 + 1;
        long salto = rangoTotal / NUM_PROCESOS;
        long resto = rangoTotal % NUM_PROCESOS; // Para distribuir números sobrantes
        long inicioIntervalo = n1;


        for (int i = 1; i <= NUM_PROCESOS; i++) {
            System.out.print("n1:" + inicioIntervalo);
            long  finIntervalo = inicioIntervalo + salto - 1;

            // Distribuir el resto en los primeros procesos
            if (i <= resto) {
                finIntervalo++;
            }

            System.out.println(" n2:" + finIntervalo);
            new Thread(new HiloSumador4(inicioIntervalo, finIntervalo,suma)).start();
            inicioIntervalo = finIntervalo + 1;
            System.out.println("Suma lanzada...");
        }


        TFin = System.currentTimeMillis();
        tiempo = TFin - TInicio;
        System.out.println("Tiempo de ejecución en milisegundos: " + tiempo);
        System.out.println("Resultado final: "+suma.getAcumulador());
    }
}

package jams.psp.ejemplos._6_elPuente;

import java.util.concurrent.ThreadLocalRandom;

/**
 * Siulación del paso de personas por un puente. Pero este paso tiene restricciones, no se puede superar un peso máximo
 * no se pueden superar un número máximo de personas simultaneas
 * 
 * @author jmartinezs
 *
 */
public class ElPuente {
	// Establecemos las constantes 
	static final int tMinNuevaPersona=1;
	static final int tMaxNuevaPersona=5;
	static final int tMinPasoPuente=5;
	static final int tMaxPasoPuente=10;

	static final int pesoMinpersona=40;
	static final int pesoMaxPersona=120;

	public static void main(String[] args) {
		Puente elPuente=new Puente();
		

		
		System.out.println("###################### Se abre el puente");
		int idPersona=1;
		
		while(true) {
			int tiempoNuevoPersona=ThreadLocalRandom.current().nextInt(tMinNuevaPersona, tMaxNuevaPersona);
			int pesoNuevaPersona=ThreadLocalRandom.current().nextInt(pesoMinpersona, pesoMaxPersona);
			
			System.out.println("Siguiente persona en "+tiempoNuevoPersona+" segundos");
			try {
				Thread.sleep(1000*tiempoNuevoPersona);
			} catch (InterruptedException e) {
				System.out.println("Interrumpido proceso princial");
			}
			Thread hiloPersona=new Thread(new Persona(elPuente,pesoNuevaPersona,tMinPasoPuente,tMaxPasoPuente,"Person"+idPersona));
			hiloPersona.start();
			idPersona++;
		}
	}

}

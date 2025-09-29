package jams.psp.ejemplos.presentacion;

public class EjP1_InfoHilo {

	public static void main(String[] args) {
		Thread t=Thread.currentThread();
		System.out.println("ID:"+t.threadId()+" Nombre:"+t.getName()+" Prioridad:"+
								t.getPriority()+" Estado:"+t.getState().toString());
		System.out.println("Vivo?:"+t.isAlive()+" Interrumpido?:"+t.isInterrupted()+" esDemonio?:"+t.isDaemon());
	}

}

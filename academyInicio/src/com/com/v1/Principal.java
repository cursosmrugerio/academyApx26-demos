package com.com.v1;

class Ave{
	String tipo = "Ave";
	void volar() {
		System.out.println("Volar ave");
	}
	
	void volarAve() {
		System.out.println("Metodo volarAve()");
	}
}

class Aguila extends Ave{
	String tipo = "Aguila";
	void volar() {
		System.out.println("Volar aguila");
	}
	
	void volarAguila() {
		System.out.println("Metodo volarAguila()");
	}
}

class AguilaCalva extends Aguila{
	void volar() {
		System.out.println("Volar aguila calva");
	}
	
	void volarAguila() {
		System.out.println("Metodo volarAguilaCalva()");
	}
}


class AguilaReal extends Aguila{
	String tipo = "AguilaReal";
	void volar() {
		System.out.println("Volar aguila real");
	}
	
	void volarAguila() {
		System.out.println("Metodo volarAguilaReal()");
	}
}

public class Principal {

	public static void main(String[] args) {
		
		AguilaReal aguila1 = new AguilaReal();
		
		Aguila aguila2 = aguila1; //UPCASTING
		
		Ave ave = aguila2;
		
		Object obj = (Object)ave;
		
		Ave ave2 = (Ave)obj; //DOWNCASTING
		
		Aguila aguila3 = (Aguila)ave2;
		
		if ( aguila3 instanceof AguilaCalva) {
			AguilaCalva aguila4 = (AguilaCalva)aguila3;
			aguila4.volar();
		}
		
		if ( aguila3 instanceof AguilaReal ar) { //JAVA 14
			System.out.println(ar.tipo); //AguilaReal
			ar.volar();
		}
		
		ave.volar();
		aguila3.volar();
		
		System.out.println(aguila3.tipo); //Aguila
		System.out.println(((AguilaReal)ave).tipo); //Ave
		
		
		System.out.println("END PROGRAM");
	}

}

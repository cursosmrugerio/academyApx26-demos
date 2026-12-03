package com.curso.v3;

class Ave extends Object {
	void volar(){
		System.out.println("Ave volar");
	}
	void aveVolar() {
		System.out.println("AveVolar();");
	}
}

class Pato extends Ave{
	@Override
	void volar(){
		System.out.println("Pato volar");
	}
	
	void patoVolar() {
		System.out.println("patoVolar();");
	}
}

class Aguila extends Ave{
	@Override
	void volar(){
		System.out.println("Aguila volar");
	}
	
	void aguilaVolar() {
		System.out.println("aguilaVolar();");
	}
}

public class Principal {

	public static void main(String[] args) {
		
		Pato pato = new Pato();
		
		//Upcasting
		
		Ave ave = pato;
		
		Object o = ave;
		
		//((Ave)o).volar();
		
		//Downcasting
		Ave otraAve = (Ave)o;
		
		
		if (otraAve instanceof Aguila) { //false
			Aguila aguila = (Aguila)otraAve; //ClassCastException
			aguila.volar(); 
		}
		
		if (otraAve instanceof Pato) { //true
			((Pato)otraAve).volar(); 
		}
		
		System.out.println("End Program");
	}

}

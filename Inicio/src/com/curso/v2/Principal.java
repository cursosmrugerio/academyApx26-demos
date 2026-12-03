package com.curso.v2;

class Ave{
	void volar(){
		System.out.println("Ave volar");
	}
	void aveVolar() {
		System.out.println("AveVolar();");
	}
}

class Pato extends Ave{
	void volar(){
		System.out.println("Pato volar");
	}
	
	void patoVolar() {
		System.out.println("patoVolar();");
	}
}

public class Principal {

	public static void main(String[] args) {
		
		Ave pato = new Pato();
		pato.volar();
		
		pato.aveVolar();
		
		((Pato)pato).patoVolar();
		
	}

}

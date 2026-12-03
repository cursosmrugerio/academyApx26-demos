package com.curso.v3;

class Bici{
}

class Moto{
}

class Coche{	
}

public class Principal {
	
	public static void main (String[] args) {
		
		Bici bici = new Bici();
		Moto moto = new Moto();
		Coche coche = new Coche();
		
		Contenedor<Moto> cont1 = new Contenedor<Moto>(moto);
		
		Contenedor<Coche> cont2 = new Contenedor<>(coche);
		
		Contenedor<Bici> cont3 = new Contenedor<>(bici);
		
		Contenedor<Double> cont4 = new Contenedor<>(Double.MAX_VALUE);
		
	}
	
}

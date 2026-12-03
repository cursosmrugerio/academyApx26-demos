package com.curso.v6;

import java.util.Random;

interface Transporte {
}

class Bici implements Transporte{
}

class Moto implements Transporte{
}

class Coche implements Transporte{	
}

public class Principal {
	
	public static void main (String[] args) {
		
		Bici bici = new Bici();
		Moto moto = new Moto();
		Coche coche = new Coche();
		
		Contenedor<Moto,Integer> cont1 = new Contenedor<>(moto);
		
		cont1.getPeso(10);
		
		Contenedor<Coche,StringBuilder> cont2 = new Contenedor<>(coche);
		
		cont2.getPeso(new StringBuilder("Hello"));
		
		cont2.getPrice(Integer.valueOf(100));
		cont2.<Double>getPrice(Double.valueOf(99.99));
		cont2.getPrice(new StringBuilder("88.88"));
		
		Contenedor<Bici,Random> cont3 = new Contenedor<>(bici);
		
		cont3.getPeso(new Random());
	}
	
}

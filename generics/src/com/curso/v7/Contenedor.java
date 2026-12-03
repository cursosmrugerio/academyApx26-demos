package com.curso.v7;

public class Contenedor<T extends Transporte, U> {

	T transporte;

	public Contenedor(T transporte) {
		this.transporte = transporte;
	}
	
	U getPeso(U u) {
		System.out.println(u);
		return u;
	}
	
	double getWeight(U u) {
		System.out.println(u);
		return 0.0;
	}
	
	<U> void getPrice(U u){
		System.out.println(u);
	}

}

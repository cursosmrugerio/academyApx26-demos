package com.curso.v5;

public class Contenedor<T extends Transporte, U> {

	T transporte;

	public Contenedor(T transporte) {
		this.transporte = transporte;
	}
	
	U getPeso(U u) {
		System.out.println(u);
		return u;
	}

}

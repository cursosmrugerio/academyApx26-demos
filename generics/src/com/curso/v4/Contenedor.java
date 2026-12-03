package com.curso.v4;

public class Contenedor<T extends Transporte> {

	T transporte;

	public Contenedor(T transporte) {
		this.transporte = transporte;
	}

}

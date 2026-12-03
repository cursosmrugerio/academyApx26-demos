package com.curso.v6;

public class Contenedor<T extends Transporte, U> {

	T transporte;

	public Contenedor(T transporte) {
		this.transporte = transporte;
	}
	
	U getPeso(U u) {
		System.out.println(u);
		return u;
	}
	
	<Z> void getPrice(Z z){
		System.out.println(z);
	}
	
	static <X> void getPrice2(X x){
		System.out.println(x);
	}

}

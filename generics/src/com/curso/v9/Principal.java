package com.curso.v9;

import java.util.ArrayList;
import java.util.List;

class Figura{
	@Override
	public String toString() {
		return this.getClass().getSimpleName();
	}
}

class Circulo extends Figura{
}

class Cuadrado extends Figura{
}

class Triangulo extends Figura{
}

public class Principal {
	public static void main(String[] args) {
		
		List<Object> listObject = new ArrayList<>();
		listObject.add(new Object());
		listObject.add(new String("Hola"));
		listObject.add(new Figura());
		listObject.add(new Cuadrado());
		//show(listObject);
		//List<? extends Figura> listObject2 = listObject;
		
		List<Figura> listFigura = new ArrayList<>();
		listFigura.add(new Figura());
		listFigura.add(new Circulo());
		listFigura.add(new Cuadrado());
		listFigura.add(new Triangulo());
		show(listFigura);
		
		List<? extends Figura> listObject3 = listFigura;
		
		List<Circulo> listCirculo = new ArrayList<>();
		listCirculo.add(new Circulo());
		listCirculo.add(new Circulo());
		listCirculo.add(new Circulo());
		show(listCirculo);
		
		List<? extends Figura> listObject4 = listCirculo;
		
	}

	//UPPER BOUNDED WILDCARD 
	private static void show(List<? extends Figura> list) {
		System.out.println("***LISTA: ? extends Figura ***");
		//list.add(new Circulo()); //TRATA AL COLLECTION SOLO DE LECTURA
		for(Figura f:list)
			System.out.println(f);
	}
	

}

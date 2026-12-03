package com.curso.v8;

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
		show(listObject);
		
		List<?> listObject2 = listObject;
		
		List<Figura> listFigura = new ArrayList<>();
		listFigura.add(new Figura());
		listFigura.add(new Circulo());
		listFigura.add(new Cuadrado());
		listFigura.add(new Triangulo());
		show(listFigura);
		
		List<?> listObject3 = listFigura;
		
		List<Circulo> listCirculo = new ArrayList<>();
		//listCirculo.add(new Figura());
		listCirculo.add(new Circulo());
		listCirculo.add(new Circulo());
		listCirculo.add(new Circulo());
		show(listCirculo);
		
		List<?> listObject4 = listCirculo;
		
	}

	//UNBOUNDED WILDCARD
	private static void show(List<?> list) {
		System.out.println("***LISTA ?***");
		//list.add(new Object()); //TRATA AL COLLECTION SOLO DE LECTURA
		for(Object o:list)
			System.out.println(o);
	}
	

}

package com.curso.v0;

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
		showObject(listObject);
		show(listObject);
		
		List<Object> listObject2 = listObject;
		
		List<Figura> listFigura = new ArrayList<>();
		//listFigura.add(new Object());
		listFigura.add(new Figura());
		listFigura.add(new Circulo());
		listFigura.add(new Cuadrado());
		listFigura.add(new Triangulo());
		//showObject(listFigura);
		showFigura(listFigura);
		show(listFigura);
		
		List<?> listObject3 = listFigura;
		
		List<Circulo> listCirculo = new ArrayList<>();
		//listCirculo.add(new Figura());
		listCirculo.add(new Circulo());
		listCirculo.add(new Circulo());
		listCirculo.add(new Circulo());
		//listCirculo.add(new Cuadrado());
		//showFigura(listCirculo);
		showCirculo(listCirculo);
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
	
	private static void showObject(List<Object> listObject) {
		System.out.println("***LISTA OBJECT***");
		listObject.add(new StringBuilder("Hello StringBuilder"));
		for(Object o:listObject)
			System.out.println(o);
	}
	
	private static void showFigura(List<Figura> listFigura) {
		System.out.println("***LISTA FIGURA***");
		for(Figura f:listFigura)
			System.out.println(f);
	}
	
	private static void showCirculo(List<Circulo> listCirculo) {
		System.out.println("***LISTA CIRCULO***");
		for(Circulo c:listCirculo)
			System.out.println(c);
	}
}

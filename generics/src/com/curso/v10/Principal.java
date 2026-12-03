package com.curso.v10;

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
		List<? super Figura> listObject2 = listObject;
		//listObject2.add(new Object());
		listObject2.add(new Cuadrado());
		
		List<Figura> listFigura = new ArrayList<>();
		listFigura.add(new Figura());
		listFigura.add(new Circulo());
		listFigura.add(new Cuadrado());
		listFigura.add(new Triangulo());
		show(listFigura);
		List<? super Figura> listObject3 = listFigura;
		
		List<Circulo> listCirculo = new ArrayList<>();
		listCirculo.add(new Circulo());
		listCirculo.add(new Circulo());
		listCirculo.add(new Circulo());
		//show(listCirculo);
		//List<? super Figura> listObject4 = listCirculo;
		
	}

	//LOWER BOUNDED WILDCARD 
	private static void show(List<? super Figura> list) {
		System.out.println("***LISTA: ? super Figura ***");
		list.add(new Triangulo()); //PUEDO INSERTAR ELEMENTOS, FIGURA O SUBCLASE DE FIGURA
		for(Object o:list)
			System.out.println(o);
	}
	

}

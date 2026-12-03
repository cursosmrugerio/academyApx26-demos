package com.curso.dia4;

import java.util.function.Consumer;

public class Principal4 {

	public static void main(String[] args) {
		
		System.out.println("METHOD REFERENCE");

		String name = "Patrobas";
		StringBuilder nombre = new StringBuilder("Filologo");
		Integer integer = Integer.valueOf(10);

		Consumer<String> cons1 = System.out::println;

		Consumer<StringBuilder> cons2 =  System.out::println;
			
		Consumer<Integer> cons3 = System.out::println;

		cons1.accept(name);
		cons2.accept(nombre);
		cons3.accept(integer);

	}

}

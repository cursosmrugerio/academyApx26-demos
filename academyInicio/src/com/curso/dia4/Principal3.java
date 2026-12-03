package com.curso.dia4;

import java.util.function.Consumer;

public class Principal3 {

	public static void main(String[] args) {
		
		System.out.println("LAMBDAS");

		String name = "Patrobas";
		StringBuilder nombre = new StringBuilder("Filologo");
		Integer integer = Integer.valueOf(10);

		// Lambdas
		Consumer<String> cons1 = x -> { 
				x = x.concat( " Epeneto");
				System.out.println(x);
			};

		//nombre = new StringBuilder("F");
			
		// Lambdas
		Consumer<StringBuilder> cons2 =  xyz -> {
			System.out.println(nombre.append("Q"));
		};
			
		
		
		// Lambdas
		Consumer<Integer> cons3 = pato -> System.out.println(pato);

		cons1.accept(name);
		cons2.accept(nombre);
		cons3.accept(integer);

	}

}

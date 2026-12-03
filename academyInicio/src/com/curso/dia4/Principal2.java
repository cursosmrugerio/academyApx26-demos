package com.curso.dia4;

import java.util.function.Consumer;

public class Principal2 {

	public static void main(String[] args) {

		String name = "Patrobas";
		StringBuilder nombre = new StringBuilder("Filologo");
		Integer integer = Integer.valueOf(10);

		// CLASE ANONIMA
		Consumer<String> cons1 = new Consumer<>() {
			@Override
			public void accept(String t) {
				System.out.println(t);
			}
		};

		// CLASE ANONIMA
		Consumer<StringBuilder> cons2 = new Consumer<>() {
			@Override
			public void accept(StringBuilder t) {
				System.out.println(t);
			}
		};

		// CLASE ANONIMA
		Consumer<Integer> cons3 = new Consumer<>() {
			@Override
			public void accept(Integer t) {
				System.out.println(t);
			}
		};

		cons1.accept(name);
		cons2.accept(nombre);
		cons3.accept(integer);

	}

}

package com.semana2.dia1.mr;

import java.util.function.*;

public class Principal2 {

	public static void main(String[] args) {
		
		Supplier<Integer> sup = () -> 10;
		Consumer<Integer> con = x -> System.out.println(x); 
		
		
		Function<String, Integer> f1 = cadena -> cadena.length();
		int r2 = f1.apply("HOLA");
		System.out.println(r2);
		
		// Function
		// T -> R
		// NombreClase::metodoInstancia;
		Function<String, Integer> f = String::length;
		int r1 = f.apply("HELLO");
		System.out.println(r1);
		
		String s1 = "HOLA";
		Supplier<Integer> supp = () -> s1.length();
		int r3 = supp.get();
		System.out.println(r3);
		
		// Objeto::metodoInstancia;
		String s2 = "HELLO";
		Supplier<Integer> supp1 = s2::length;
		int r4 = supp1.get();
		System.out.println(r4);
		
		// NombreClase::staticMethod
		
		IntBinaryOperator ibo = Integer::max;
		
		int res = ibo.applyAsInt(2, 8);
		
		System.out.println(res);
		
	}

}

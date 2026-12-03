package com.curso.dia4.function;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class StreamTest0 {

	public static void main(String[] args) {
		
		//                    MUTABLE, INSERTAR O ELIMINAR
		List<String> items0 = new ArrayList<>();
		System.out.println(items0.getClass().getName());
				
		//                    MUTABLE, NO SE PUEDE INSERTAR O ELIMINAR
		List<String> items1 = Arrays.asList("apple", "banana", "cherry", "date");
		
		System.out.println(items1.getClass().getName());
		
//		items1.set(0, "manzana");
//		items1.add("platano");
//		items1.forEach(System.out::println);
//		
	
		//                    INMUTABLE
		List<String> items2 = List.of("apple", "banana", "cherry", "date");
		//items2.set(0, "manzana");
		//items2.remove(3);
		
		System.out.println(items2.getClass().getName());
		
	}

}

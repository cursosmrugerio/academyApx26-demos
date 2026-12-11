package com.curso.v0;

import java.time.*;

public class Principal2 {
	
	public static void main(String[] args) {
		
//		String saludo = "Hello";
//		//saludo.concat("World");
//		saludo+="World";
//		System.out.println(saludo); 
		
		//INMUTABLES
		var date = LocalDate.of(2024, Month.JANUARY, 20); 
		date.plusDays(10); 
		System.out.println(date); 
		
	}

}

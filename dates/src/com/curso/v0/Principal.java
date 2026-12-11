package com.curso.v0;

import java.time.*;

public class Principal {

	public static void main(String[] args) {

		System.out.println(LocalDate.now()); 
		System.out.println(LocalTime.now()); 
		System.out.println(LocalDateTime.now()); 
		System.out.println(ZonedDateTime.now());
		
		var date = LocalDate.of(2022, Month.JANUARY, 20); 
		System.out.println(date); // 2022–01–20 14: 
		date = date.plusDays(2); 
		System.out.println(date); // 2022–01–22 16: 
		date = date.plusWeeks(1); 
		System.out.println(date); // 2022–01–29 18: 
		date = date.plusMonths(1); 
		System.out.println(date); // 2022–02–28 20: 
		date = date.plusYears(5); 
		System.out.println(date); // 2027–02–28
		date = date.plusDays(1); 
		System.out.println(date);
		
		var date1 = LocalDate.of(2024, Month.JANUARY, 20); 
		var time = LocalTime.of(5, 15); 
		//                           static,
		LocalDateTime dateTime = LocalDateTime.of(date1, time) //Regresa un Object
							.minusDays(1) //instancia
							.minusHours(10) //instancia
							.minusSeconds(30); //instancia
		
		System.out.println(dateTime);
		
		
	}

}

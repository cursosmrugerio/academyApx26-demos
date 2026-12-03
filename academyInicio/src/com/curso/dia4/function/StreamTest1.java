package com.curso.dia4.function;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamTest1 {

	public static void main(String[] args) {
		
		List<String> items = Arrays.asList("apple", "banana", "cherry", "date");
		//                                    5         6                  4
		
		
		List<Integer> result = items.stream()
								.filter(s ->  s.contains("a"))
								//.map(x -> x.length())
								.map(String::length)
								.sorted()
								.collect(Collectors.toList());
		
		 System.out.println(result);
		
		
	}

}

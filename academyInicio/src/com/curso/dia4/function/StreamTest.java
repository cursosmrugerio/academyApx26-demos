package com.curso.dia4.function;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamTest {

	public static void main(String[] args) {
		
		List<String> items = Arrays.asList("apple", "banana", "acherry", "date");
		
		Stream<String> stream = items.stream();
		
		//Predicate<T> : T t -> boolean
		
		Predicate<String> pre = s ->  s.startsWith("a");
		
		Stream<String> stream2 = stream.filter(pre);
		
		List<String> result = stream2.collect(Collectors.toList());
		
		 System.out.println(result);
		
		
	}

}

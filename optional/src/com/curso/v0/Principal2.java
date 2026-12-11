package com.curso.v0;

import java.util.Optional;
import java.util.stream.Stream;

public class Principal2 {

	public static void main(String[] args) {

		System.out.println("*Optional*");
		
		Stream<String> stream = Stream.of("Patrobas","Filologo");
		
		Optional<Integer> opt = stream.findAny() //Optional<String>
									  .filter(n -> n.contains("a")) //Optional<String>
									  .map(x -> x.length()); //Optional<Integer>
		
		System.out.println(opt.get());
		
		System.out.println("*Stream*");
		
		Stream<String> stream2 = Stream.of("Patrobas","Filologa");
		
		long r =				stream2.filter(n -> n.contains("a")) //Stream<String>
									   .peek(System.out::println)
									   .map(x -> x.length())
									   .peek(System.out::println) //Stream<Integer>
									   .count(); //CIERRA
		

		System.out.println("End Program:" + r);
		
		
		System.out.println("* Optiona & Stream*");
		
		Stream<String> stream3 = Stream.of("Patrobas","Filologo");
		
		Stream<Integer> other = stream3.findAny() //Optional<String>
									  .filter(n -> n.contains("a")) //Optional<String>
									  .map(x -> x.length()) //Optional<Integer>
									  .stream();
		
	}

}

package com.curso.v0;

import java.util.Optional;
import java.util.stream.Stream;

public class Principal {

	public static void main(String[] args) {

		
		Stream<String> stream = Stream.of("Patrobas","Filologo");
		
		Optional<String> res = stream.findAny();
		
		System.out.println(res);
		
		System.out.println(res.get());
		
		System.out.println(res.orElse("Epeneto"));
		
		System.out.println(res.orElseThrow(UnsupportedOperationException::new));
		
		System.out.println("********************");
		
		Stream<String> stream2 = Stream.of();
		
		Optional<String> res2 = stream2.findAny();
		
		System.out.println(res2);
		
		System.out.println(res2.isEmpty());
		
		System.out.println(res2.orElse("Epeneto"));
		
		System.out.println(res2.orElseGet(() -> new StringBuilder("Andronico").toString()));
		
		System.out.println(res2.orElseThrow(UnsupportedOperationException::new));
		
	}

}

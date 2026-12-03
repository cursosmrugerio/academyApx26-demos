package com.curso.dia4;

import java.util.function.Consumer;

class MyConsumer implements Consumer<String>{
	@Override
	public void accept(String s) {
		System.out.println(s);
	}
}

public class Principal1 {

	public static void main(String[] args) {

		String name = "Patrobas";
		
		Consumer<String> cons = new MyConsumer();
		
		cons.accept(name);
		
		
	}

}

package com.curso.dia4;

import java.io.PrintStream;

public class Principal {

	public static void main(String[] args) {

		String name = "Epeneto";
		
		System.out.println(name);
		
		PrintStream ps = System.out;
		
		ps.println(name);
		
		PrintStream ps1 = System.err;
		
		ps1.println(name);
		
	}

}

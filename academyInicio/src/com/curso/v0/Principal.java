package com.curso.v0;

public class Principal {

	public static void main(String[] args) {

		String cadena = "Hello"; //OBJECTO INMUTABLE 
		StringBuilder sb = new StringBuilder("Hola"); //OBJECTO MUTABLE
		int x = 5; //PRIMITIVOS
		
		cadena = transforma(cadena,sb,x);
		
		System.out.println(cadena); //HelloWorld
		//System.out.println(sb);  //HolaMundo
		//System.out.println(x);  //5 
		
	}

	private static String transforma(String cadena, StringBuilder sb, int x) {

		
		sb.append("Mundo");
		x+=5;
		
		return cadena.concat("World");
		
		//System.out.println(cadena); //HelloWorld
		//System.out.println(sb); 
		
	}

}

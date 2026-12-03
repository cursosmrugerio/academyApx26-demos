package com.curso.v1;

public class Principal {

	public static void main(String[] args) {

		String cadena = "Hello"; //OBJETOS INMUTABLES
		StringBuilder sb = new StringBuilder("Hola"); //OBJECTOS MUTABLES
		int x = 5; //PRIMITIVOS
		
		cadena = transforma(cadena,sb,x);
		
		System.out.println(cadena);  //HelloWorld
		System.out.println(sb);  //HolaMundo
		System.out.println(x); //5
	}

	private static String transforma(String cadena, StringBuilder sb, int x) {
		
		
		sb.append("Mundo");
		x+=5; //x = x + 5  //-= //*= 
		
//		System.out.println(cadena);
//		System.out.println(sb);
//		System.out.println(x);
		
		return cadena.concat("World");
		
	}

}

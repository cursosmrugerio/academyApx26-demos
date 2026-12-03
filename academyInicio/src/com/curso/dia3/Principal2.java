package com.curso.dia3;

public class Principal2 {

	public static void main(String[] args) {

		
		String s1 = "Hello";
		String s2 = "Hello"; //1 Objecto String
		
		String s3 = new String("Hello"); //2 Objectos String
		
		System.out.println(s1==s3); //false
		
		System.out.println(s1==s3.intern()); //true
		
		System.out.println(s1==s3); //false
		
	}

}

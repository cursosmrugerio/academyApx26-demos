package com.curso.dia4;

//CHECKED 
class Exc1 extends RuntimeException {}
class Exc2 extends Exception {}

public class Test {
	
	static void a() throws Exc1 {
		
		try {
            System.out.print("Try ");
        } catch (Exc1 e) {
            System.out.print("Catch ");
        } 
		
	}
	
	public static void main(String args[])  {
		
		try {
			a();
		} catch (Exc1 e) {
            System.out.println("Caught1");
        } 
		
	}

}

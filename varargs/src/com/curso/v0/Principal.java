package com.curso.v0;

public class Principal {
	
	public static void main(String... args) {
		ejecuta();
		ejecuta(1,new int[]{0});
		ejecuta(1,2,new int[] {0});
		//ejecuta(1,2,3);
	}
	
	static void ejecuta(int... datos) {
		System.out.println("A");
	}
	
	static void ejecuta(int s1,int... datos) {
		System.out.println("B");
	}
	
	static void ejecuta(int s1, int s2 ,int... datos) {
		System.out.println("C");
	}

}

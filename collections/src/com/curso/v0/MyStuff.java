package com.curso.v0;

public class MyStuff extends Object{
	String name; //HAS-A

	MyStuff(String n) {
		name = n;
	}

	public static void main(String[] args) {
		MyStuff m1 = new MyStuff("guitar"); //<====
		m1.name = null;
		//MyStuff m2 = new MyStuff("tv");
		MyStuff m2 = new MyStuff("wwwwwwwwwwwwwwwwwwwwwwwww");;
		                  //this     parametro
		System.out.println(m2.equals(m1)); //true 
	}

	public boolean equals(Object o) {
		MyStuff m = (MyStuff) o;
		
		if (m.name != null) {
			return true;
		}
		return false;
	}
}
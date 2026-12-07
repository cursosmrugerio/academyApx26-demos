package com.curso.v0;

import java.util.Objects;

public class MyStuff2 extends Object{
	String name; //HAS-A

	MyStuff2(String n) {
		name = n;
	}

	public static void main(String[] args) {
		MyStuff2 m1 = new MyStuff2("guitar"); //<====
		m1.name = null;
		//MyStuff m2 = new MyStuff("tv");
		MyStuff2 m2 = new MyStuff2("wwwwwwwwwwwwwwwwwwwwwwwww");;
		                  //this     parametro
		System.out.println(m2.equals(m1)); //true 
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		MyStuff2 other = (MyStuff2) obj;
		return Objects.equals(name, other.name);
	}


}
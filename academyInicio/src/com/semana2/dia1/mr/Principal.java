package com.semana2.dia1.mr;

import java.util.function.*;

class Student{
	
	String name;
	int edad;
	double promedio;
	
	public Student() {}
	
	public Student(String name) {
		this.name = name;
	}
	
	public Student(String name, int edad) {
		this.name = name;
		this.edad = edad;
	}
	
	public Student(String name, int edad, double promedio) {
		this.name = name;
		this.edad = edad;
		this.promedio = promedio;
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", edad=" + edad + ", promedio=" + promedio + "]";
	}

}

public class Principal {
	public static void main(String[] args) {
		//Supplier<Student> supplier = () -> new Student();
		Supplier<Student> supplier = Student::new;
		Student student1 = supplier.get();
		System.out.println(student1);
		
		//Function<String,Student> function = x -> new Student(x);
		Function<String,Student> function = Student::new;
		Student student2 = function.apply("Epeneto");
		System.out.println(student2);
		
		BiFunction<String,Integer,Student> bifunction = Student::new;
		Student student3 = bifunction.apply("Patrobas",20);
		System.out.println(student3);
		
		TriFuncion<String,Integer,Double,Student> trifunction = Student::new;
		Student student4 = trifunction.aplicar("Andronico",30,20.0);
		System.out.println(student4);
		
		TriFuncionAcademy trifunctionacad = Student::new;
		Student student5 = trifunctionacad.apliquemos("Filologo",25,30.0);
		System.out.println(student5);
		
		
		//String resultado = obtener("Hello", Student::new);
		
	}
}

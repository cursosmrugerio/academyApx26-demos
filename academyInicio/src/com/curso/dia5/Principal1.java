package com.curso.dia5;

import java.util.Arrays;
import java.util.List;


class Empleado implements Comparable<Empleado>{
	
	private String nombre;
	private int edad;
	private double sueldo;
	
	public Empleado(String nombre, int edad, double sueldo) {
		this.nombre = nombre;
		this.edad = edad;
		this.sueldo = sueldo;
	}
	
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public int getEdad() {
		return edad;
	}
	public void setEdad(int edad) {
		this.edad = edad;
	}
	public double getSueldo() {
		return sueldo;
	}
	public void setSueldo(double sueldo) {
		this.sueldo = sueldo;
	}

	@Override
	public String toString() {
		return "Empleado [nombre=" + nombre + ", edad=" + edad + ", sueldo=" + sueldo + "]";
	}
	
	@Override
	public int compareTo(Empleado o) {
		return this.edad - o.edad;
	}

//	@Override
//	public int compareTo(Empleado o) {
//		if (this.edad > o.edad)
//			return 999;
//		else if ( this.edad < o.edad)
//			return -333;
//		else
//			return 0;
//	}
	
}

public class Principal1 {

	public static void main(String[] args) {

		Empleado emp1 = new Empleado("Patrobas",20, 56.00);
		Empleado emp2 = new Empleado("Filologo",40, 30.00);
		Empleado emp3 = new Empleado("Andronico",30, 28.00);
		Empleado emp4 = new Empleado("Epeneto",26, 100.00);
		
		Empleado[] empls = {emp1,emp2,emp3,emp4};
		
		Arrays.sort(empls);
		
		List<Empleado> lista = Arrays.asList(empls);
		
		//lista.forEach(pato -> System.out.println(pato));
		lista.forEach(System.out::println);
		
	}

}

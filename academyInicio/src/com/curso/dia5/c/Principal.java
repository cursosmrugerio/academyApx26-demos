package com.curso.dia5.c;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

class Empleado{
	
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
	
}

public class Principal {

	public static void main(String[] args) {

		Empleado emp1 = new Empleado("Patrobas",20, 56.00);
		Empleado emp2 = new Empleado("Filologo",40, 30.00);
		Empleado emp3 = new Empleado("Andronico",30, 28.00);
		Empleado emp4 = new Empleado("Epeneto",26, 100.00);
		
		Empleado[] empls = {emp1,emp2,emp3,emp4};
		List<Empleado> lista = Arrays.asList(empls);
		
		System.out.println("*** POR EDAD DESCENDENTE***");
		Comparator<Empleado> compEdad = (e1,e2) -> e2.getEdad() - e1.getEdad();
		Arrays.sort(empls, compEdad);
		lista.forEach(System.out::println);
		
		System.out.println("*** POR SUELDO ***");
		Comparator<Empleado> compSueldo = (pato1,pato2) -> (int)(pato1.getSueldo() - pato2.getSueldo());
		Arrays.sort(empls, compSueldo);
		lista.forEach(System.out::println);
		
		System.out.println("*** POR NOMBRE ***");
		
		Arrays.sort(empls,(x1,x2) -> x1.getNombre().compareTo(x2.getNombre()));
		lista.forEach(System.out::println);
		
	}

}

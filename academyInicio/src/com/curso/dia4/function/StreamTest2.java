package com.curso.dia4.function;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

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

public class StreamTest2 {

	public static void main(String[] args) {
		
		Empleado emp1 = new Empleado("Patrobas",20, 56.00);
		Empleado emp2 = new Empleado("Filologo",40, 30.00);
		Empleado emp3 = new Empleado("Andronico",30, 28.00);
		Empleado emp4 = new Empleado("Epeneto",26, 100.00);
		
		List<Empleado> listaEmp = new ArrayList<>();
		
		listaEmp.add(emp1);
		listaEmp.add(emp2);
		listaEmp.add(emp3);
		listaEmp.add(emp4);
		
		List<Empleado> lista = listaEmp.stream()
									//.sorted( (e1,e2) -> e1.getEdad() - e2.getEdad() )
									//.sorted((e1,e2) -> (int)(e1.getSueldo() - e2.getSueldo()) )
									.sorted((e1,e2) -> e1.getNombre().compareTo(e2.getNombre()) )
									.collect(Collectors.toList());
		
		
		lista.forEach(System.out::println);
		
		
		
	}

}

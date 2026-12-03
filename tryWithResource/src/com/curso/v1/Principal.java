package com.curso.v1;

public class Principal {

	//JAVA 7 TRY WITH RESOURCE
	public static void main(String[] args) {

		try (ConexionMongoDb con = new ConexionMongoDb()) {
			con.open();
		} catch (Exception e) {
			e.printStackTrace();
		} 
//		finally {
//			System.out.println("Paso por finally");
//		}
	}
}

package com.curso.v0;

public class Principal {

	//JAVA 6
	public static void main(String[] args) {

		ConexionMongoDb con = new ConexionMongoDb();
		
		try {
			con.open();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			System.out.println("Paso por finally");
			try {
				con.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}
}

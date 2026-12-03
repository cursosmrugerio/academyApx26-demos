package com.curso.v2;

public class Principal {

	
	public static void main(String[] args) {

		try (ConexionMongoDb conMongo = new ConexionMongoDb();
			 ConexionMySql conMs = new ConexionMySql()) {
			conMongo.open();
			conMs.open();
		} catch (Exception e) {
			e.printStackTrace();
		} 

	}
}

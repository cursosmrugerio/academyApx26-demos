package com.curso.v1;

public class ConexionMongoDb implements AutoCloseable {
	
	void open() throws Exception {
		System.out.println("Abrir Conexion MongoDb");
		//throw new Exception("Error al conectar a MongoDb");
	}
	
	public void close() throws Exception {
		System.out.println("Cerrar Conexion MongoDb");
		//throw new Exception("Error al cerrar  MongoDb");
	}

}

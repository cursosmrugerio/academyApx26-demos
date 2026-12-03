package com.curso.v0;

public class ConexionMongoDb {
	
	void open() throws Exception {
		System.out.println("Abrir Conexion MongoDb");
		throw new Exception("Error al conectar a MongoDb");
	}
	
	void close() throws Exception {
		System.out.println("Cerrar Conexion MongoDb");
		//throw new Exception("Error al cerrar  MongoDb");
	}

}

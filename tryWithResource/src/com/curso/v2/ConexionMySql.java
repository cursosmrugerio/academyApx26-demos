package com.curso.v2;

public class ConexionMySql implements AutoCloseable {
	
	void open() throws Exception {
		System.out.println("Abrir Conexion Mysql");
		//throw new Exception("Error al conectar a MongoDb");
	}
	
	public void close() throws Exception {
		System.out.println("Cerrar Conexion Mysql");
		//throw new Exception("Error al cerrar  MongoDb");
	}

}

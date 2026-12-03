package com.semana2.dia1;

public class Principal2 {
	
	
	// Menos restrictivo al mas restrictivo
	// private -> default* -> protected -> public
	
	class One{
		long foo() {
			return 5;
		}
	}
	
	class Two extends One{

		
//		byte foo() {
//			return 0;
//		}
		
	}
}

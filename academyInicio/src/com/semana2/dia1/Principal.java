package com.semana2.dia1;

public class Principal {
	
	
	// Menos restrictivo al mas restrictivo
	// private -> default* -> protected -> public
	
	class One{
		void foo() {}
	}
	
	class Two extends One{
		@Override
		public void foo() {}
		
//		int foo() {
//			return 0;
//		}
		
		int foo(String cadena) {
			return 0;
		}
	}
}

package com.semana2.dia3.a;

class Test3{
	
	public static void main(String... strings ) {
		                  
		//                     0  1  2
		int ia[][][] = new int[2][4][8];
		
		System.out.println( ia.length ); //2
		
		System.out.println( ia[0].length ); //4
		System.out.println( ia[1].length ); //4

		//System.out.println( ia[2].length ); 
		
		System.out.println( ia[0][0].length ); //8
		//.... [0,0] [0,1] [0,2] [0,3]
		//.... [1,0] [1,1] [1,2] [1,3]
		System.out.println( ia[1][3].length ); //8

		
	}
}
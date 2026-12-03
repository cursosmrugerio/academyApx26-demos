package com.semana2.dia3.a;

class Test{
	
	public static void main(String... strings ) {
		
		var i = 4; //int
		
		//                     0    1    2
		//                     4    3    
		int ia[][][][] = new int[i][i = 3][i][1];
		
		System.out.println( ia.length ); //4
		
		System.out.println( ia[0].length ); //3
		System.out.println( ia[1].length ); //3
		System.out.println( ia[2].length ); //3
		System.out.println( ia[3].length ); //3
		
		System.out.println( ia[0][0].length ); //3
		
		System.out.println( ia[0][0][0].length );
		
		//System.out.println( ia[4].length ); //3
		

		
	}
}
package com.curso.v11;

public class Principal {

	public static void main(String[] args) {
		
//		long pri = 10;
//		
//		Long l = (long)10;
//		
//		double d = 1000L;
		//Double cantidad = 1000D;
		
//		char ch1 = 97 + 1;
//		System.out.println(ch1);

		Box<Double> box1 = new Box<>(Double.valueOf("1000.00"));
		Box<Integer> box2 = new Box<>(1000);
		Box<Float> box3 = new Box<>((float)0.0);
		Box<Long> box4 = new Box<>(100L);
		
		System.out.println(box1.getValue()); //Double
		System.out.println(box2.getValue()); //Integer
		System.out.println(box3.getValue()); //Float
		System.out.println(box4.getValue()); //Long
		
	}
}

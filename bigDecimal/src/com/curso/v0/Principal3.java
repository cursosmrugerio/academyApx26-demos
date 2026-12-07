package com.curso.v0;

import java.math.BigDecimal;

public class Principal3 {
	public static void main(String[] args) {
		BigDecimal d1 = new BigDecimal("0.3");
		BigDecimal d2 = new BigDecimal("0.2");
		
		System.out.println(d1.subtract(d2));
		
		BigDecimal d3 = d1.subtract(d2);
		System.out.println(d3);
		
	}
}

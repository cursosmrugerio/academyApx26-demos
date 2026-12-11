package com.curso.v0;

import java.time.*;

public class Periodo2 {

    public static void main(String[] args) {
        LocalDate start = LocalDate.of(2022, Month.JANUARY, 1);
        				       //static
        Period period = Period.ofYears(1) //NO regresa un Object
        		.ofWeeks(1); //static
        
        System.out.println(start.plus(period));
        
        System.out.println(Period.of(2,4,6));
        

    }


}
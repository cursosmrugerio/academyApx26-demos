package com.curso.dia5;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Ordenamiento2 {
    public static void main(String[] args) {
    	
        List<String> names = List.of("Kevin","Andrea","Laila","Josias");
        
        List<String> names1 = new ArrayList<>(names);

        Stream<String> stream = names1.stream();
        
        List<String> res = stream
                 .map(s -> { 
                	 names1.set(0, "z"); 
                	 return s.concat("x");
                  })
                 .collect(Collectors.toList());
       
        System.out.println(names1);
    }
}







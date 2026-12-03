package com.curso.dia5;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Ordenamiento {
    public static void main(String[] args) {
    	
        List<String> names = new ArrayList<>();
        names.add("Kevin");
        names.add("Andrea");
        names.add("Laila");
        names.add("Josias");
        
        Stream<String> stream = names.stream();
        Stream<String> streamOther = names.stream();

        List<String> namesOrder = stream
                 .sorted()
                 .collect(Collectors.toList());
        
        List<String> namesOrder1 = streamOther
                .filter(s -> s.startsWith("A"))
                .collect(Collectors.toList());

        System.out.println(namesOrder);
        System.out.println(namesOrder1);
    }
}







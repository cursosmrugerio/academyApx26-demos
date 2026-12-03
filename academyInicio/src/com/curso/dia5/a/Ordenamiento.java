package com.curso.dia5.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Ordenamiento {
    public static void main(String[] args) {
        List<Integer> numbersList = new ArrayList<>();
        numbersList.add(3);
        numbersList.add(1);
        numbersList.add(9);
        numbersList.add(8);

        //Collection
        
        Comparator<Integer> comparator = Collections.<Integer>reverseOrder();
        
        List<Integer> numbersOrder = numbersList.stream()
                                                .sorted(comparator)
                                                .collect(Collectors.toList());

        System.out.println(numbersOrder);
    }
}
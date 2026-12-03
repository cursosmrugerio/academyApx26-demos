package com.semana2.dia1;

import java.util.List;
import java.util.function.Predicate;

class Person {
    //var name = new String("Patrobas");
	String name;
    public Person(String name) {
        this.name = name;
    }
    @Override
    public String toString() {
        return name;
    }
}

// PREDICATE<T>
// T t -> boolean

public class Test {
	
    static List<Person> filter(List<Person> input, Predicate<Person> predicate) {
        return input.stream().filter(predicate).toList();
    }
    public static void main(String[] args) {
        var a = new Person("John");
        var b = new Person("Jane");
        var c = new Person("Mark");
        
        var input = List.of(a, b, c);
        
        Predicate<Person> predicate = p -> !p.name.startsWith("J");
        var output = filter(input, predicate);
        
        //Predicate<Person> predicate = p -> p.name.startsWith("J");
        //var output = filter(input, predicate.negate());
        
        
        
        System.out.println(output);
        
        
    }
}
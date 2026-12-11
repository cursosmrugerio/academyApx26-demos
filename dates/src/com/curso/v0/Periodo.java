package com.curso.v0;

import java.time.*;

public class Periodo {

    public static void main(String[] args) {
        LocalDate start = LocalDate.of(2022, Month.JANUARY, 1);
        LocalDate end = LocalDate.of(2022, Month.MARCH, 30);
        Period period = Period.ofMonths(1);

        performAnimalEnrichment(start, end, period);
        
        LocalTime time = LocalTime.now();
        
        time.plus(period);
    }

    private static void performAnimalEnrichment(
            LocalDate start, LocalDate end, Period period) {

        LocalDate upTo = start;

        while (upTo.isBefore(end)) { //true
            System.out.println("give new toy: " + upTo);
            upTo = upTo.plus(period);
        }
    }
}
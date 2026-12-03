package com.semana2.dia2;

public class Bees {
    public static void main(String[] args) {
        try {
            new Bees().go();
        } catch (Exception e) {
            System.out.println("thrown to main");
        }
    }
    void go() throws InterruptedException {
        System.out.print("1 ");
        wait(5000); //5 segs
        System.out.print("2 ");
    }
}
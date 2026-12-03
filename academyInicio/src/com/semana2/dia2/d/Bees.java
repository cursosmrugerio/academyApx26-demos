package com.semana2.dia2.d;

public class Bees {
    public static void main(String[] args) {
        try {
            new Bees().go();
        } catch (Exception e) {
            System.out.println("thrown to main");
        }
    }
    void go() throws InterruptedException {
    	Runnable runn = () -> {};
        Thread t1 = new Thread(runn);
        t1.start();
        
        synchronized(t1) {
	        System.out.print("1 ");
	        t1.wait(5000);
	        System.out.print("2 ");
        }
    }
}
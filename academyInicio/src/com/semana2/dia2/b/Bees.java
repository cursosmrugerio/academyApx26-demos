package com.semana2.dia2.b;

public class Bees {
	//UN SOLO THREAD *main*
    public static void main(String[] args) {
        try {
            new Bees().go();
        } catch (Exception e) {
            System.out.println("***thrown to main***");
        }
    }
    void go() throws InterruptedException {
        System.out.println("1 ");
                
        synchronized(this) {
        	System.out.println(this.getClass().getSimpleName());
        	System.out.println("Thread: "+Thread.currentThread().getName());
        	wait(5000);
        }
        
        System.out.println("2 ");
    }
}
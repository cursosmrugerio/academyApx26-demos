package com.semana2.dia2.a;

class Pato{}

public class Bees {
	//UN SOLO THREAD *main*
    public static void main(String[] args) {
        try {
            new Bees().go();
        } catch (Exception e) {
            System.out.println("***thrown to main*** "+e.getClass().getName());
        }
    }
    void go() throws InterruptedException, IllegalMonitorStateException {
        System.out.println("1 ");
        
        Pato pato = new Pato();
        
        synchronized(pato) {
        	System.out.println("Thread: "+Thread.currentThread().getName());
        	this.wait(5000); //Puede lanzar una exception Checked o una Unchecked
        }
        
        System.out.println("2 ");
    }
}
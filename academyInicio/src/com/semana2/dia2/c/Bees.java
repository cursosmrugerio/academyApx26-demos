package com.semana2.dia2.c;

public class Bees {
	// UN SOLO THREAD *main*
	public static void main(String[] args) {
		try {
			new Bees().go();
		} catch (Exception e) {
			System.out.println("***thrown to main***");
		}
	}

	synchronized void go() throws InterruptedException {
		System.out.println("1 ");

		System.out.println(this.getClass().getSimpleName());
		System.out.println("Thread: " + Thread.currentThread().getName());
		wait(5000);

		System.out.println("2 ");
	}
}
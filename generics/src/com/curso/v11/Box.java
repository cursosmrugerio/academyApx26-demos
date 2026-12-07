package com.curso.v11;

public class Box<T extends Number> {
	private T value; //HAS-A

	public Box(T value) {
		this.value = value;
	}

	public T getValue() {
		return value;
	}
}
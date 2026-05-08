package com.example;

public class App {

	static double sumar(double a, double b) {

		double c = a + b;

		return c;
	}

	public static void main(String[] args) {

		double a = 2.2;
		double b = 2.2;

		sumar(a, b);

		a = 3;
		b = 3;

		sumar(a, b);

		a = 4;
		b = 4;

		sumar(a / 2, b * 2);

	}
}

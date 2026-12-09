package com.ExceptionHandling;

public class UncheckedExe {

	public static void main(String[] args) {
		try {
			int a = 10;
			int b = 0;
			int result = a / b;

			System.out.println(result);

		} catch (ArithmeticException e) {
			System.err.println("Cannot divide with zero");
		}
		
		System.out.println("Program Continues It is a Gracfull Termination");
	}

}

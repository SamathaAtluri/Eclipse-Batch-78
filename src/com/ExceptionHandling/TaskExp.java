package com.ExceptionHandling;

import java.util.Scanner;

public class TaskExp {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try {
			System.out.println("Enter First Number:");
			String n1 = sc.next();
			
			System.out.println("Enter Second Number:");
			String n2 = sc.next();
			
			int a=Integer.parseInt(n1);
			int b=Integer.parseInt(n2);
			
			int result = a/b;
			
			System.out.println("result:"+result);
			
		}
		catch(NumberFormatException e1) {
			System.err.println("Plese enter a valid number");		}
		
		
		catch(ArithmeticException e) {
			System.err.println("ArithmeticException Handled Gracefully through catch block");
			
		}
		
		int [] arr= {10,20,30,40,50};
		
		try {
			System.out.println("Enter array index:");
			int index = sc.nextInt();
			
			System.out.println("Array elements:"+arr[index]);
			
		
		}catch(ArrayIndexOutOfBoundsException e2){ 
			System.err.println("Invalid array Index");
			
		}
			System.out.println("Programs Continues");
			 sc.close();
	}
	
		

	}



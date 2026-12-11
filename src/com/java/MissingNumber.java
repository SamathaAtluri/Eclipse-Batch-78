package com.java;

import java.util.ArrayList;


public class MissingNumber {

	public static void main(String[] args) {

		ArrayList <Integer> l1 = new ArrayList<>();
		
		l1.add(1);
		l1.add(3);
		l1.add(4);
		l1.add(6);
		l1.add(8);
		
		for(int i=l1.get(0);i<l1.get(l1.size()-1);i++) {
			if(!l1.contains(i)) {
				System.out.println(i);
			}
			
		}
		
		
		
		
		
		
		
	}

	

}

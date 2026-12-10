package com.Collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class Iterator1 {

	public static void main(String[] args) {

		Collection<Integer> c1 = new ArrayList<>();

		c1.add(10);
		c1.add(23);
		c1.add(30);
		c1.add(40);
		c1.add(55);
		c1.add(60);
		c1.add(77);

		int evenCount = 0;
		int oddCount = 0;
		Iterator<Integer> itr = c1.iterator();
		while (itr.hasNext()) {
			Integer c = itr.next();
			if (c % 2 == 0) {
				evenCount++;
			} else {
				oddCount++;
			}
		}
		System.out.println("Even Count:" + evenCount);
		System.out.println("Odd Count:" + oddCount);

	}

}

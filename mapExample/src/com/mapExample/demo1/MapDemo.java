package com.mapExample.demo1;

import java.util.HashMap;
import java.util.Map;

public class MapDemo {
	public static void main(String[] args) {
		
		Map m1= new HashMap();
		m1.put(1, "MAX");
		m1.put(2, "joe");
		m1.put(3, "sam");
		m1.put(4, 10.5f);
		m1.put(11.5f, true);
		m1.put('a', false);
		
		System.out.println(m1);
		System.out.println(m1.containsKey(4));
		System.out.println(m1.containsValue(true));
	}
}

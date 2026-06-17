package com.lsbi.loandept;

public class Test {
      public static void main(String[] args) {
		SingletonDeom s1 = SingletonDeom.demo();
		SingletonDeom s2 = SingletonDeom.demo();
		System.out.println(s1.hashCode());
		System.out.println(s2.hashCode());
	}
}

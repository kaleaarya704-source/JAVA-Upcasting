package com.upcasting;

public class Driver {

		public static void main(String[] args) {
			Parent p = new Child();
			System.out.println(p.a);
			System.out.println(p.b);
			//System.out.println(c.c);
			//System.out.println(c.d);
		}
}

package com.upcasting;

import java.util.Scanner;

public class Driver1 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Press 1 for Mini");
		System.out.println("Press 2 for Sedan");
		System.out.println("Press 3 for SUV");
		
		int choice = s.nextInt();
		Car c=null;
		
		switch(choice)
		{
		case 1 :{
			c=new Mini();
			System.out.println(c);
			break;
		}
		case 2 :{
			c=new Sedan();
			System.out.println(c);
			break;
		}
		case 3 :{
			c=new SUV();
			System.out.println(c);
			break;
		}
		default:System.out.println("Choose correct option.");
		}
		s.close();
	}
}

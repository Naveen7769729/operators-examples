	package com.codegnan.operatorsexamples;

import java.util.Scanner;

public class Text {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=10,b=20,c=30;
		String d="codegnan";
		System.out.println(a+b+c+d);
		System.out.println(b+c+d+a);
		System.out.println(c+d+a+b);
		System.out.println(d+a+b+c);
         int x=10;
		 int y =++x;
		 int z=x++;   
		System.out.println(y);
		System.out.println(x);
		System.out.println   (10<20);
		System.out.println(10|2);
		System.out.println(10^2);
		Scanner scanner=new Scanner(System.in);
		System.out.println("enter the age");
		int age=scanner.nextInt();
		String result=age>18? "eligible to vote":"not eligible";
		System.out.println(result);
				

	}

}

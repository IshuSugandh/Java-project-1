package in.ishu.basic;

import java.util.Scanner;

public class Factorial {
	public static void main(String[] args) {
	    Scanner kb=new Scanner(System.in);
		System.out.println("Enter a Number");
		int num=kb.nextInt();
		int i=1;
		int fact=1;
		while(i<=num){
		    fact=fact*num;
		    num--;
		    
		}
		System.out.println("Factorial is: "+fact);
	}
}

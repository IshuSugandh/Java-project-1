package in.ishu.basic;

import java.util.Scanner;

public class Table {
	public static void main(String[] args) {
	    Scanner kb= new Scanner(System.in);
		System.out.println("Enter a number for table");
		int num=kb.nextInt();
		for(int i=1;i<=10;i++){
		    System.out.println(num+" X "+i+" = "+i*num);
		}
		
	}
}

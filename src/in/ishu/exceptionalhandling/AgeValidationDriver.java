package in.ishu.exceptionalhandling;

import java.util.Scanner;

public class AgeValidationDriver {
	public static void main(String[] args) {
		 Scanner kb=new Scanner(System.in);
       System.out.println("Enter the age");
       int age=kb.nextInt();
    
         AgeValidation.age(age); //static method called with class name
	}
}

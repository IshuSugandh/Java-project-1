package in.ishu.exceptionalhandling.customexception;

import java.util.Scanner;

public class MyExceptionDriver {
	public static void main(String[] args) {
		
        Scanner kb= new Scanner (System.in);
        System.out.println("Enter a number");
        int num=kb.nextInt();
        try{
            if(num<0){ //if number is negative then it will throw our custom exception 
            throw new InvalidInputException("Please does not enter negative number");
            }
        }catch(InvalidInputException ex){//catch block to handle exception
            System.out.println(ex.getMessage());//printing msg we entered
            ex.printStackTrace();
        }
        System.out.println("User entered "+num);
    }
}

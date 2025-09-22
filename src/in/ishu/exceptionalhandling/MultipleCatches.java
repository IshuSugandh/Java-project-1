package in.ishu.exceptionalhandling;

import java.util.Scanner;

public class MultipleCatches {
	public static void main(String[] args) {
		try{
            System.out.println("Enter Operation you want to perform\n 1.Division\n 2.Accessing Array's Element");
            Scanner kb= new Scanner (System.in);
            int choice=kb.nextInt();
            switch(choice){
                case 1: {
                        System.out.println("Enter 1st number");
                        int num1=kb.nextInt();
                         System.out.println("Enter 2nd number");
                        int num2=kb.nextInt();
                        int ans=num1/num2;
                         System.out.println("Division is: "+ans);
                         break;
                 }
                case 2:{
                    int [] arr={10,20,30,40,50};
                    System.out.println("Enter which element you want to access from 0 to 4th index");
                    int index=kb.nextInt();
                    System.out.println("Element is: "+arr[index]);
                    break;
                }
                default:
                    System.out.println("Plz choose the given options only");
                    break;
            }
        }catch(ArithmeticException ex){
           System.out.println("Denominator cannot be ZERO"+ ex.getMessage()); 
           ex.printStackTrace();
        }catch(ArrayIndexOutOfBoundsException ex){
            System.out.println("array size is only 5..Plz access within the range"+ ex.getMessage()); 
           ex.printStackTrace();
        }
	}
}

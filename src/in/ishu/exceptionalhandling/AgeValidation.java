package in.ishu.exceptionalhandling;

public class AgeValidation {
	 public static void age(int age){ //a static method
	        try{
	            if(age<=0 || age>150)
	                throw new IllegalArgumentException("Please Enter a valid age");
	            System.out.println("Your age is: "+age);
	        }catch(IllegalArgumentException ex){
	            System.out.println(ex.getMessage());
	            ex.printStackTrace();
	        }
	    }
}

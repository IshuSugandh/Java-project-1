package in.ishu.basic;

public class Sum {
	public static void main(String[] args) {
	    int sum=0;
	    int add=0;
		
		for(int i=0;i<10;i++){
		    
		    sum=sum+2;
		    add=add+sum;
		    	System.out.println(sum);
		    
		    
		}
		System.out.println("Sum of first 10 even number is: "+add);
	}
}

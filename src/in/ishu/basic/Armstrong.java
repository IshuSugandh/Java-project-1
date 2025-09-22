package in.ishu.basic;

import java.util.Scanner;

public class Armstrong {
	public static void main(String[] args) {
	    Scanner kb= new Scanner(System.in);
		System.out.println("Enter number to find armstrong");
		int num=kb.nextInt();
		int rem=0;
		int sum=0;
		int ans;
		int count=0;
		ans=num;
		int k=num;
		while(num!=0){
		    
		     num=num/10;
		     count++;
		}
	    
	    while(ans!=0){
	        
	        int mul=1;
	        rem=ans%10;
	        while(count!=0){
	            mul=mul*rem;
	        }
	        
	        sum=sum+mul;
	        ans=ans/10;
	    }
	    if(sum==k){
	        System.out.println("It is an armstrong number");
	    }else{
	        System.out.println("It is not an armstrong number");
	    }
	}
}

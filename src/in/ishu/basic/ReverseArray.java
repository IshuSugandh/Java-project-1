package in.ishu.basic;

public class ReverseArray {
	public static void main(String[] args) {
	    int[]arr={10,20,30,40,50};
	    int []brr=new int[5];
	    int j=4;
	    System.out.println("Before reversing array");
	    
	    for(int n:arr){
	        
	        System.out.println(n);
	    }
	    
	    for(int i=0;i<5;i++){
	        
	        brr[i]=arr[j];
	        j--;
	    }
	    
	    System.out.println("After reversing array");
	    for(int n:brr){
	        System.out.println(n);
	    }
		
	}
}

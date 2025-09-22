package in.ishu.basic;

public class MaxMin {
	public static void main(String[] args) {
	    int [] arr= {10,20,30,40,50};
	    int max=arr[0];
	    for(int i=1;i<5;i++){
	        if(arr[i]>max){
	            max=arr[i];
	        }
	    }
		System.out.println("Maximum number is: "+max);
		
		int min=arr[0];
	    for(int i=1;i<5;i++){
	        if(arr[i]<min){
	            min=arr[i];
	        }
	    }
		System.out.println("Maximum number is: "+min);
	}
}

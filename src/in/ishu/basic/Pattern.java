package in.ishu.basic;

public class Pattern {
	public static void main(String[] args) {
		
		for(int i=1; i<=5; i++){
		    
		    for(int j=1; j<=i; j++){
		        System.out.print("*");
		    }
		     System.out.println();
		}
		for(int i=1; i<=5; i++){
		    
		    for(int j=1; j<=i; j++){
		        System.out.print(j);
		    }
		     System.out.println();
		}
		for(char i='A'; i<='E'; i++){
		    
		    for(char j='A'; j<=i; j++){
		        System.out.print(j);
		    }
		     System.out.println();
		}
		int count=1;
		for(int i=1; i<=3; i++){
		    
		    for(int j=1; j<=i; j++){
		        System.out.print(count+" ");
		        count++;
		    }
		     System.out.println();
		}
		
	}
}

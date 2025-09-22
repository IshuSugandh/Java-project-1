package in.ishu.interfaces;

public class UseProgrammer {
public static void main(String[] args) {
	Computer comp=null;
	 comp=new Desktop("HP");
	System.out.println(comp.getBrand()); 
	
	comp=new Laptop("DELL");
	System.out.println(comp.getBrand()); 
	
	}
}

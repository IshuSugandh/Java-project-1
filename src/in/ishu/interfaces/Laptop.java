package in.ishu.interfaces;

public class Laptop implements Computer {
	
	private String brand;
	
 public String getBrand() {
		return brand;
	}

	

public Laptop(String brand) {
	this.brand = brand;
		System.out.println("Laptop object created...");
	}

}

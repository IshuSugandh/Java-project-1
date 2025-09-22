package in.ishu.interfaces;

public class Desktop implements Computer {
		 private String brand;

		public String getBrand() {
			return brand;
		}

		

		public Desktop(String brand) {
			this.brand = brand;
			System.out.println("Desktop object created...");
		}
		 
		
}

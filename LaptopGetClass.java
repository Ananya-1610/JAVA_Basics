class Laptop{
	String brand;
	Laptop(String brand){
		this.brand = brand;
	}
}

class LaptopGetClass{
	public static void main(String[]args){
		Laptop l = new Laptop("Acer");
		System.out.println(l.getClass());
	}
}
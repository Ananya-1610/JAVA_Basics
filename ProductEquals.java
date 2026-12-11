class Product{
	int id;
	String pname;
	Product(int pid,String name){
		this.id = pid;
		this.pname = name;
	}
}
class ProductEquals{
	public static void main(String[]args){
		Product s1 = new Product(445,"LAPTOP");
		Product s2 = s1;
		Product s3 = new Product(445,"laptop");
		System.out.println("Checking s1 and s2");
		System.out.println(s1.equals(s2));
		System.out.println("Checking s1 and s3");
		System.out.println(s1.equals(s3));
		
	}
}
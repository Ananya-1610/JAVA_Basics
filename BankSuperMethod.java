class BankAccount{
	int ac_no = 1120123;
	void display(){
		System.out.println("Ac/no : "+ac_no);
	}
}
class Saving extends BankAccount{
	float bal = 345.28f;
	void display(){
		super.display();
		System.out.println("Balance : "+bal);
	}
}
public class BankSuperMethod{
	public static void main(String[]args){
		new Saving().display();
	}
	
}
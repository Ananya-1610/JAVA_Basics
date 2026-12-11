class BankAccount{
	String AccHolder;
	double balance;
	
	void createAcc(String name,double amt){
		AccHolder = name;
			
		balance = amt;
	}
	void display()
{
	System.out.println("Account Holder : "+AccHolder);
	System.out.println("Balance : "+balance);
}
}
public class BankDemo{
	public static void main(String[]args){
		BankAccount b = new BankAccount();
		b.createAcc("Divya",5000);
		b.display();
	}
}

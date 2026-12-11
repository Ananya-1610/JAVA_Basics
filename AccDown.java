class Account{
	int ac_no = 1234;
	void display(){
		System.out.println("Ac/no : "+ac_no);
	}
}
class Savings extends Account{
	void sav_show(){
		System.out.println("This is a savings account");
	}
}
class Current extends Account{
	void cur_show(){
		System.out.println("This is a current account");
	}
}
class AccDown{
	public static void main(String[]args){
		Account a1 = new Savings();
		Account a2 = new Current();
		
		Savings s = (Savings)a1;
		Current c = (Current)a2;
		
		s.display();
		s.sav_show();
		c.cur_show();
		
	}
}

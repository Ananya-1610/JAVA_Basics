class Self{
	void voice(){
		System.out.println("I wanna let go of everything....");
	}
}
class Mine extends Self{
	void voice(){
		System.out.println("Oh Sai.. Ee kshanam okke okka korika..");
	}
	void display(){
		voice();
		super.voice();
	}
}
public class ParentMethod{
	public static void main(String[]args){
		Mine m = new Mine();
		m.display();
	}
}
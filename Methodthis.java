class College{
	void display(){
		System.out.println("Done with LIFE!!!!!");
	}
	void show(){
		this.display();
	}
}
public class Methodthis{
	public static void main(String[] args){
		College c = new College();
		c.show();
	}
}
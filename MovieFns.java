import java.util.Scanner;
class Movie{
	int mid;
	String title;
	String lang;
	float rating;
	
	Movie(int mid,String title,String lang,float rating){
		this.mid = mid;
		this.title = title;
		this.lang = lang;
		this.rating = rating;
	}
	public String  toString(){
	return mid+"	"+title+"	"+lang+"	"+rating;}	
}
public class MovieFns{
	public static void main(String[]args){
		Movie m1 = new Movie(116,"Sarvam Maaya","Malayalam",8.6f);
		Movie m2 = new Movie(116,"Sarvam Maaya","Malayalam",8.6f);
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("MENU\n1.toString()\n2.getClass()\n3.equals\n4.hashCode()\n5.EXIT");
		while(true){
			System.out.print("Enter your choice : ");
			int ch = sc.nextInt();
			
			switch(ch){
				case 1:
					System.out.println(m1);
					break;
				case 2:
					System.out.println(m1.getClass());
					break;
				case 3:
					System.out.println(m1.equals(m2));
					break;
				case 4:
					System.out.println(m1.hashCode());
					break;
				case 5:
					System.exit(0);
				default:
					System.out.println("Invalid Choice...");
			}
		}
	}
	
}
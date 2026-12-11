import java.lang.IllegalArgumentException;
class Election{
	public static void main(String[]args){
		int a = -1;
		try{
			if(a<0){
				throw new IllegalArgumentException("Neg");
			}
			System.out.println("pos");
		}
	}
}
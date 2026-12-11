import java.util.ArrayList;
class Arraypack{
	public static void main(String[] args){
		ArrayList<String> names = new ArrayList<>();
		
		names.add("Ananya");
		names.add("Bindu");
		names.add("Athulya");
		names.add(1,"Suresh");
		names.add("Ahalya");
		
		
		System.out.println("names:" +names);
		//System.out.println("names:" +names.get(0));
		
		names.remove("Ahalya");
		for(int i=0;i<names.size();i++)
			System.out.print(names.get(i)+"	");
		
		//for(String name:names){
			//System.out.println(name);
		//}
		names.set(1,"Janaki");
		System.out.println(names);
		
		if(names.contains("Janaki")){
			System.out.println("Mutti");
		}
		else{
			System.out.println("Muttashi");
		}
		names.clear();
		System.out.println(names);
		
		System.out.println(names.isEmpty());

		
		
		
	}
}
class Building{
	float sqft;
	int no_of_floors = 2;
	Building()
	{
		sqft = 1400.00f;
	}
	void display(){
		System.out.println("Square Feet : "+sqft);
	}
}
class House extends Building{
	House(){
		super();
	}
	
	int no_bedrooms = 5;
	void display(){
		super.display();
		System.out.println("No of floors : "+super.no_of_floors);
		System.out.println("No of bedrooms : "+no_bedrooms);
	}
}
class HouseBuilding{
	public static void main(String[]args){
		new House().display();
	}
}
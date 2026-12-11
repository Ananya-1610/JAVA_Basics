class Hospital{
	String Hname;
	String place;
	Hospital(){
		Hname = "Appollo Hospitals";
		place = "EKM";
	}
	void display(){
		System.out.println("Location : "+place);
	}
}
class Doctor extends Hospital{
	String name;
	String dept;
	Doctor(){
		name = "Dr. Madhavi";
		dept = "Gyno";
	}
	void display(){
		System.out.println("Doctor serves in "+Hname);
		super.display();
		System.out.println("Doctor's name: "+name);
		System.out.println("Dept : "+dept);
	}
}
class HospDoc{
	public static void main(String[]args){
		Doctor d = new Doctor();
		d.display();
	}
}
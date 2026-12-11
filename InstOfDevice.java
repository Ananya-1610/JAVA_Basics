class Device{
	void show(){
		System.out.println("DEVICE class's method is called");
	}
}
class Mobile extends Device{
	void mob_show(){
		System.out.println("Mobile is a child class of Device.");
	}
}
class Smartphone extends Device{
	void sm_show(){
		System.out.println("Life become uneasy without smartphones these days!");
	}
}
class InstOfDevice{
	public static void main(String[]args){
		Device d1 = new Mobile();
		Device d2 = new Smartphone();
		if (d1 instanceof Mobile){
			Mobile m = (Mobile)d1;
			m.mob_show();
		}
		if (d2 instanceof Smartphone){
			Smartphone sm = (Smartphone)d2;
			sm.sm_show();
		}
	}
}

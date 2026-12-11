//Constructors are not inherited by child class
class Parent{
	Parent(){
		System.out.println("Parent Constructor");
	}
}
class Child extends Parent{
	Child(){
		System.out.println("Child Constructor");
	}
}
class ConstInheritance{
	public static void main(String[]args){
		Child c = new Child();
	}
}
abstract class Employee{
	String name;
	int eid;
	float salary;
	
	Employee(int eid,String name,float salary){
		this.eid = eid;
		this.name = name;
		this.salary = salary;
	}
	void displayEmployee(){
		System.out.println("Employee Details:\nName :"+name);
		System.out.println("Employee ID : "+eid);
		System.out.println("Salary: "+salary);
	}
	abstract void calculateBonus();
	
	final void companyPolicy(){
		System.out.println("Company Policy");
	}
	
	@Override
	public String toString(){
		return "EID: "+eid+"Name: "+name+"Salary: "+salary;
	}
}
class Manager extends Employee{
	String dept;
	Manager(int eid, String name, float salary, String dept) {
        super(eid, name, salary);
        this.dept = dept;
    }
	@Override
    void calculateBonus() {
        float bonus = salary * 0.20f;
        System.out.println("Manager Bonus : " + bonus);
    }
	@Override
	void display(){
		super.display();
		System.out.println("Dept : "+dept);
	}
}
class SenioManager extends Manager{
	int teamSize;
	Manager(int eid, String name, float salary, String dept,) {
        super(eid, name, salary);
        this.dept = dept;
    }
	
}
	


/*Create snr manager extending manager
create snr manager object
display all child class fields and methods
demonstrate upcasting.
Employee e = new SeniorManager();
Call calculateBonus() and observe runtime ppolymorphism.
use of instance of check ehether the object is a snr manager.
Peform downcasting.
SeniorManager sm = (SeniorManager)e;

call the final method companyPolicy()
Explain that the companyPolicy cant be overridden becoz it is declared final.
Obserev the constructor execution order from Employee-> Manager-> Senior MAnager


abstract class Employee {
    String name;
    int eid;
    float salary;

    Employee(int eid, String name, float salary) {
        this.eid = eid;
        this.name = name;
        this.salary = salary;
        System.out.println("Employee Constructor");
    }

    void displayEmployee() {
        System.out.println("\nEmployee Details:");
        System.out.println("Name : " + name);
        System.out.println("Employee ID : " + eid);
        System.out.println("Salary : " + salary);
    }

    abstract void calculateBonus();

    final void companyPolicy() {
        System.out.println("Company Policy: Follow company rules.");
    }

    @Override
    public String toString() {
        return "EID: " + eid + " Name: " + name + " Salary: " + salary;
    }
}


class Manager extends Employee {
    String dept;

    Manager(int eid, String name, float salary, String dept) {
        super(eid, name, salary);
        this.dept = dept;
        System.out.println("Manager Constructor");
    }

    @Override
    void calculateBonus() {
        float bonus = salary * 0.20f;
        System.out.println("Manager Bonus : " + bonus);
    }

    @Override
    void displayEmployee() {
        super.displayEmployee();
        System.out.println("Department : " + dept);
    }
}


class SeniorManager extends Manager {
    int teamSize;

    SeniorManager(int eid, String name, float salary, String dept, int teamSize) {
        super(eid, name, salary, dept);
        this.teamSize = teamSize;
        System.out.println("Senior Manager Constructor");
    }

    @Override
    void calculateBonus() {
        float bonus = salary * 0.30f;
        System.out.println("Senior Manager Bonus : " + bonus);
    }

    @Override
    void displayEmployee() {
        super.displayEmployee();
        System.out.println("Team Size : " + teamSize);
    }
}


class EmployeeDemo {
    public static void main(String[] args) {

        // Creating SeniorManager object
        SeniorManager sm1 =
            new SeniorManager(101, "Ananya", 50000, "Computer Science", 10);

        // Display all fields
        sm1.displayEmployee();

        // Calling child class methods
        sm1.calculateBonus();

        // toString()
        System.out.println(sm1);

        // Upcasting
        Employee e = new SeniorManager(
            102, "Rahul", 70000, "Development", 15
        );

        System.out.println("\n--- Upcasting ---");

        // Runtime polymorphism
        e.calculateBonus();

        // instanceof
        if (e instanceof SeniorManager) {
            System.out.println("e is a SeniorManager object.");
        }

        // Downcasting
        SeniorManager sm = (SeniorManager) e;

        System.out.println("\n--- Downcasting ---");
        sm.displayEmployee();
        sm.calculateBonus();

        // final method
        System.out.println("\n--- Company Policy ---");
        sm.companyPolicy();
    }
}
*/
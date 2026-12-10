package assign3;

public class Employee {
	int id;
	String name;
	double salary;
	
	Employee(int id, String name, double salary){
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	
	double CalculateAnnualSalary() {
		salary = salary * 12;
		return salary;
	}
	
	void display() {
		System.out.println("id: " + id);
		System.out.println("name: " + name);
		System.out.println("salary: " + salary);
		System.out.println("annual salary: " + CalculateAnnualSalary());
		System.out.println("------------------------");
	}
	
	public static void main(String[] args) {
		Employee obj1 = new Employee(100,"shanish",60000.0);
		Employee obj2 = new Employee(102,"manish",50000.0);
		Employee obj3 = new Employee(103,"shizara",20000.0);
		
	
		obj1.display();
		obj2.display();
		obj3.display();
		
	}

}

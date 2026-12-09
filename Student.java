package assign3;

public class Student {
	int studentId;
	String studentName;
	String course;
	
	void display() {
		System.out.println("id: " + studentId);
		System.out.println("name: " + studentName);
		System.out.println("course: " + course);
	}

	public static void main(String[] args) {
		Student obj = new Student();
		obj.display();
	}

}
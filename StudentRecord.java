package assign3;

public class StudentRecord {
	int studentRoll;
	String studentName;
	int studentMarks;
	
	StudentRecord(int studentRoll,String studentName,int studentMarks){
		this.studentRoll = studentRoll;
		this.studentName = studentName;
		this.studentMarks = studentMarks;
	}
	
	StudentRecord(StudentRecord s){
		this.studentRoll = s.studentRoll;
		this.studentName = s.studentName;
		this.studentMarks = s.studentMarks;
	}
	
	
	void display() {
		System.out.println(studentRoll);
		System.out.println(studentName);
		System.out.println(studentMarks);
	}
	public static void main(String[] args) {
		StudentRecord obj1 = new StudentRecord(1,"shanish",100);
		StudentRecord obj2 = new StudentRecord(obj1);
	
		
		obj1.display();
		obj2.display();
		
	}

}

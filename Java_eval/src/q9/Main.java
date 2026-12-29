package q9;
class Student{
	static int id = 101;
	static String name = "Steve Harrington";
	int age = 18;
	String address = "Indiana";
	
	static void showInfo() {
		System.out.println("Id : "+id);
		System.out.println("Name : "+name);
	}
	
	void displayInfo() {
		// TODO Auto-generated method stub
		System.out.println("Age : "+age);
		System.out.println("Address : "+address);
	}
}

public class Main {
	public static void main(String[] args) {
		Student.showInfo();
		Student student = new Student();
		student.displayInfo();
	}
}

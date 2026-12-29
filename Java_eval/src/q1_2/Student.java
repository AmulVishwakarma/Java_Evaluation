package q1_2;

import q1_1.Library;

public class Student extends Library{
	public static void main(String[] args) {
		Student student = new Student();
		System.out.println(student.name);
		System.out.println(student.address);
	}
}

class Student2 {
	public static void main(String[] args) {
		Library library = new Library();
		System.out.println(library.name);
	}
}


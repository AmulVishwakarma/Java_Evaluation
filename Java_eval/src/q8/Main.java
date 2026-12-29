package q8;

public class Main {
	public static void main(String[] args) {
		Student student = new Student("Asha", 20);
		student.display();
	}

	static class Student {
		private final String name;
		private final int age;

		Student(String name, int age) {
			this.name = name;
			this.age = age;
		}

		void display() {
			System.out.println("Name: " + name);
			System.out.println("Age: " + age);
		}
	}
}

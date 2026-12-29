package q17;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {
	public static void main(String[] args) {
		List<Student> students = new ArrayList<>();
		students.add(new Student("Ravi", 82));
		students.add(new Student("Asha", 91));
		students.add(new Student("Maya", 82));

		Comparator<Student> byMarksThenName = Comparator
				.comparingInt(Student::getMarks)
				.thenComparing(Student::getName);

		students.sort(byMarksThenName);

		System.out.println("Students sorted by marks, then name:");
		for (Student student : students) {
			System.out.println(student);
		}
	}

	private static class Student {
		private final String name;
		private final int marks;

		Student(String name, int marks) {
			this.name = name;
			this.marks = marks;
		}

		String getName() {
			return name;
		}

		int getMarks() {
			return marks;
		}

		@Override
		public String toString() {
			return "Student{name='" + name + "', marks=" + marks + "}";
		}
	}
}
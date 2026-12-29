package q2;

import java.util.HashMap;
import java.util.Map;

public class Hashmap {

	public static void main(String[] args) {
		Map<Integer, String> students = new HashMap<>();

		students.put(101, "Asha");
		students.put(102, "Ravi");
		students.put(103, "Mina");

		System.out.println("Students: " + students);
		System.out.println("Student 102: " + students.get(102));
		System.out.println("Contains ID 103: " + students.containsKey(103));

		System.out.println("All entries:");
		for (Map.Entry<Integer, String> entry : students.entrySet()) {
			System.out.println(entry.getKey() + " -> " + entry.getValue());
		}

		students.remove(101);
		System.out.println("After removing ID 101: " + students);
	}
}

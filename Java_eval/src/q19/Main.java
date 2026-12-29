package q19;

public class Main {
	public static void main(String[] args) {
		Dog dog = new Dog("Buddy");
		dog.displayDetails();
		dog.makeSound();
	}
}

class Animal {
	protected String name;

	Animal(String name) {
		this.name = name;
	}

	void makeSound() {
		System.out.println("Animal makes a sound");
	}
}

class Dog extends Animal {
	private final String name = "Dog";

	Dog(String animalName) {
		super(animalName);
	}

	void displayDetails() {
		System.out.println("Subclass field: " + name);
		System.out.println("Parent field: " + super.name); // Refers to the parent's field.
	}

	@Override
	void makeSound() {
		super.makeSound();
		System.out.println("Dog barks");
	}
}

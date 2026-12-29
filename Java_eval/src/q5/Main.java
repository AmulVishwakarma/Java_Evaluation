package q5;

class Library{
	static int id = 101;
	static String name = "Gyaan Library";
	String category = "All";
	String address = "Borivali";
	
	static void showInfo() {
		System.out.println("Name : "+name);
		System.out.println("Id : "+id);
	}
	
	void displayInfo() {
		// TODO Auto-generated method stub
		System.out.println("Category : "+category);
		System.out.println("Address : "+address);
	}
}

public class Main {
	public static void main(String[] args) {
		Library library = new Library();
		library.displayInfo();
		Library.showInfo();
	}
}

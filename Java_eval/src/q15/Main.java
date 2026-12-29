package q15;

class Library{
	//Global
	int id = 101;
	
	//Static
	static String address = "Borivali";
	
	static void displayInfo() {
		//Local
		String name = "Gyaan Library";
		System.out.println("Name : "+ name);
		System.out.println("Address : "+address);
	}
	
}


public class Main {
	public static void main(String[] args) {
		Library library = new Library();
		System.out.println("ID : "+library.id);
		Library.displayInfo();
	}
}

package q1_1;


public class Library{
	public String name = "Gyaan Library";
	private int libCode = 101;
	String category = "All";
	protected String address = "Borivali";
	private void showInfo() {
		// TODO Auto-generated method stub
		System.out.println(name);
		System.out.println(libCode);
		System.out.println(category);
		System.out.println(address);
	}
	public static void main(String[] args) {
		Library library = new Library();
		library.showInfo();
	}

}

class Main {
	public static void main(String[] args) {
		Library library = new Library();
		System.out.println(library.name);
		System.out.println(library.category);
		System.out.println(library.address);
	}
}

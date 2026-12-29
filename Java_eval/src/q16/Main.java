package q16;

class Book {
	private int id;
	private String name;
	private String author;
	private double price;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	@Override
	public String toString() {
		return "Book [id=" + id + ", name=" + name + ", author=" + author + ", price=" + price + "]";
	}
}

public class Main {
	public static void main(String[] args) {
		Book book = new Book();
		book.setId(1);
		book.setName("Musafir cafe");
		book.setAuthor("abc");
		book.setPrice(250);

		System.out.println(book.getId());
		System.out.println(book.getName());
		System.out.println(book.getAuthor());
		System.out.println(book.getPrice());

	}
}

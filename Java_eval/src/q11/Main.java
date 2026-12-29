package q11;

import java.util.Objects;

class Emp{
	int id;
	String name;
	double salary;
	public Emp(int id, String name, double salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	@Override
	public int hashCode() {
		return Objects.hash(Integer.valueOf(id), name, Double.valueOf(salary));
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Emp other = (Emp) obj;
		return id == other.id && Objects.equals(name, other.name)
				&& Double.doubleToLongBits(salary) == Double.doubleToLongBits(other.salary);
	}
	@Override
	public String toString() {
		return "Emp [id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}
	
	
}

public class Main {
	public static void main(String[] args) {
		Emp emp = new Emp(1, "tom", 25000);
		Emp emp2 = new Emp(1, "tom", 25000);
		Emp emp3 = new Emp(2, "harry", 30000);
		System.out.println(emp.equals(emp2));
		System.out.println(emp3);
	}
}

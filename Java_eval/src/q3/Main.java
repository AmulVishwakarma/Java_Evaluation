package q3;

class Accountant{
	public void calsal(double sal) {
		// TODO Auto-generated method stub
		System.out.println("Accountant : "+sal);
	}
}

class Manager extends Accountant{
	@Override
	public void calsal(double sal) {
		// TODO Auto-generated method stub
		System.out.println("Manager : "+sal);
	}
}

class TeamLeader extends Manager{
	@Override
	public void calsal(double sal) {
		// TODO Auto-generated method stub
		System.out.println("Team leader : "+sal);
	}
}

class Employee extends Manager{
	@Override
	public void calsal(double sal) {
		// TODO Auto-generated method stub
		System.out.println("Employee : "+sal);
	}
}
public class Main {
	public static void main(String[] args) {
		Accountant accountant = new Accountant();
		accountant.calsal(50000);
		
		Manager manager = new Manager();
		manager.calsal(45000);
		
		TeamLeader leader = new TeamLeader();
		leader.calsal(40000);
		
		Employee employee = new Employee();
		employee.calsal(30000);
	}
}

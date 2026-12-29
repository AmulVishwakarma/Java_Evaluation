package q14;

abstract class Payment{
	public abstract void calSal(double sal);
	public void calSal(double sal, double bonus) {
		System.out.println(sal+bonus);
	}
}

class Emp extends Payment{

	@Override
	public void calSal(double sal) {
		// TODO Auto-generated method stub
		System.out.println(sal);
	}
	
	@Override
	public void calSal(double sal, double bonus) {
		// TODO Auto-generated method stub
		super.calSal(sal, bonus);
	}
}

public class Main {
	public static void main(String[] args) {
		Emp emp = new Emp();
		emp.calSal(25000);
		emp.calSal(25000, 2500);
	}
}

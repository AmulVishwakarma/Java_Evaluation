package q12;

class Calculator{
	void add(double num1, double num2) {
		System.out.println(num1+num2);
	}
	void add(double num1, double num2,double num3) {
		// TODO Auto-generated method stub
		System.out.println(num1+num2+num3);
	}
}

public class Main {
	public static void main(String[] args) {
		Calculator calculator = new Calculator();
		calculator.add(2,2);
		calculator.add(2, 2, 2);
	}
}

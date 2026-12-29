package q20;

class demo{
	int num1 = 12;
	int num2 = 0;
	
	 void meth1() {
		// TODO Auto-generated method stub
		System.out.println(num1/num2);
	}
}

public class Main {
	
	public static void main(String[] args) {
		demo demo = new demo();
		try {
			demo.meth1();
		}catch (ArithmeticException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
}

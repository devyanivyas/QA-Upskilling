package demo;

public class Swap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// a =b;
		// b =c;
		// a = c;
		
		int a = 5;
		int b = 9;
		int c = 0;
		System.out.println("Original value of a is:"+a);
		System.out.println("Original value of b is:"+b);
		
		//Swap logic by using third variable.
		c=a;
		a=b;
		b=c;
		System.out.println("New value to a is:"+a);
		System.out.println("New value to b is:"+b);
		System.out.println("New value to c is:"+c);
	}

}

package MethodOveriding;



class A{
	double print()
	{
		return 0;
		
	}
}
class B extends A{
	double print()
	{
		return 10.5;
	}
}

public class Methodoveriding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		B b=new B();
		System.out.println(b.print());

	}

}

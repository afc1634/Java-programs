package Inheritance;


//single inheritance
class Apple{
	int a=100;
	void display()
	{
		System.out.println(a);
	}
}
	
class Ball extends Apple{
		int b=200;
		void show()
		{
			System.out.println(b);
		}
	}
	
	//multilevel inheritance

class Cat extends Ball
{
	int c=300;
	void print()
	{
		System.out.println(c);
	}
}

public class InheritanceDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Ball b=new Ball();
		 b.show();
		 b.display();
		 
		 
		 
		 //multi level
		 
		 Cat c=new Cat();
		 c.display();
		 c.show();
		c.print();
		

	}

}

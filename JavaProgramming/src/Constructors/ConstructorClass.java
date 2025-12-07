package Constructors;

public class ConstructorClass {
	int x,y;
	
	  //1.constructor is used for intilizing the data and 2 types default and parametrized constructor.
	//default constructor
	ConstructorClass()
	{
		x=100;
		y=200;
	}
	
	//parametrized constructor
	ConstructorClass(int a,int b)
	{
		x=a;
		y=b;
	}
	void display()
	{
		System.out.println("The values of x and y are"+ " "+x+" "+y);
	}

	

}

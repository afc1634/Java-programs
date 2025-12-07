package firstprogram;

public class LargestOfTwoNumbers {
	
	public static void main(String[]args)
	{
	   
	 int a=20,b=10;
	     /*using ifelse
	  if(a>b)
	  {
		System.out.println("A is largest number is " +a);
	
	  }
	  else
		  System.out.println("Bis largest number is " +b);*/
		
		//using ternary operator
	 int r=(a>b)?a:b;
		System.out.println("largest of two numbers between a and b is " +r);
		
		
		
	}

}

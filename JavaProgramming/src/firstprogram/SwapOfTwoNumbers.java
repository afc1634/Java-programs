package firstprogram;

public class SwapOfTwoNumbers {

	public static void main(String[] args) {
	    int a=10,b=20;
	    //int temp;
	    System.out.println("Before swap of two numbers are :"+a+" "+b);
	    //using temp varaibale
	    /*temp=a;
	    a=b;
	    b=temp;*/
	    
	    //using arithmetic operator  ----approach 1
	    
	    /*a=a+b;
	    b=a-b;
	    a=a-b;*/
	    
	    //approach 2
	    /*a=a*b;
	    b=a/b;
	    a=a/b;*/
	    
	    //approach 3
	    
	    b=a+b-(a=b);
	    
	    
	    
	    
	    
	    
	    
	    
	    System.out.println("After swap of two numbers are:" +a+" "+b);

	}

}

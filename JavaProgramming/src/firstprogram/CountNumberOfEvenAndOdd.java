package firstprogram;

public class CountNumberOfEvenAndOdd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=2345678;
		int num1;
		int evencount=0;
		int oddcount=0;
		while(num>0) {
			num1=num%10;
			if(num1%2==0)
			{
				evencount++;
			}
			else
			{
				oddcount++;
			}
			num=num/10;
			
		}
    System.out.println("The count of even digits in a number "+evencount);
    System.out.println("The count of odd digits in a number "+oddcount);
    
	}

}

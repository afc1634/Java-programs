package firstprogram;

public class CountOfNumberInADigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=12340;
		int count=0;
		while(n>0)
		{
			n=n/10;
			count++;
		}
		System.out.println("The no of digits in a number is "+count);

	}

}

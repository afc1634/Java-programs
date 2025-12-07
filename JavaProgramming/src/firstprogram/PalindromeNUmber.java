
package firstprogram;

public class PalindromeNUmber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        int num=1046401;
        int num1;
        num1=num;
        int rev=0;
        while(num>0)
        {
        	rev=rev*10+num%10;
        	num=num/10;
        			
        }
        if(num1==rev)
        {
        	System.out.println("Palindrome number");
        }
        else
        	System.out.println("Not a palindrome number");
	}

}

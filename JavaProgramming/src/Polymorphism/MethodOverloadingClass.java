package Polymorphism;

public class MethodOverloadingClass {
	int x=100,y=200;
	
	 void add()
	 {
		 System.out.println(x+y);
	 }
	 void add(int a, int b)
	
	 {
		 System.out.println(a+b);
		 
	 }
	 void add(int a,int b,int c)
	 {
		 System.out.println(a+b+c);
		 
	 }
	 
	 void add(int a,double b)
	 {
		 System.out.println(a+b);
	 }
	 void add(double a,int b)
	 {
		 System.out.println(a+b);
		 
	 }
	 
	 void add(int a,double b,int c)
	 {
		 System.out.println(a+b+c);
		 
	 }
	 void add(double a,int b,int c)
	 {
		 System.out.println(a+b+c);
		 
	 } 
}

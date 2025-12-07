package Methods;

public class MethodsMainClass {

	public static void main(String[] args) {
		MethodsClass mc=new MethodsClass();
		mc.display();
	String	s=mc.m2();
	System.out.println(s);
	mc.m3("john");	
    System.out.println(mc.m4("smith"));
	}

}

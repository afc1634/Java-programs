package Constructors;

public class ConstructorStudentClass {
	
	int sid;
	String sname;
	char grade;
	
	
	ConstructorStudentClass(int id,String name,char gr)
	{
		
		sid=id;
		sname=name;
		grade=gr;
	}
	void print()
	{
	System.out.println(sid+" "+sname+" "+grade);
	}
	

}

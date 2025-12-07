package classandobject;

public class EmployeeClass {
      int eid;
      int esal;
      String ename;
      String job;
      void display()
      {
    	  System.out.println(eid);
    	  System.out.println(esal);
    	  System.out.println(ename);
    	  System.out.println(job);
      }
      
      
      
    	  public static void main(String[] args)
   
    	  {
    		  EmployeeClass emp1=new EmployeeClass();
        	  emp1.eid=100;
        	  emp1.ename="John";
        	  emp1.job="manager";
        	  emp1.display();
        	   
    	  }
    	  
    	  
      
      
}

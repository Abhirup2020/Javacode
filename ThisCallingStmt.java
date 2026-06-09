package module2;
public class ThisCallingStmt 
{
	ThisCallingStmt(double a)                      //this is my Constructor
	{
		System.out.println("This is my Statement 3");
	}
	ThisCallingStmt(int a)                      //this is my Constructor
	{
		this();
		System.out.println("This is my Statement 1");
	}
	ThisCallingStmt()                      //this is my Constructor
	{
		this(7.78);
		System.out.println("This is my Statement 2");
	}
	public static void main(String[] args) //main method
	{
		
		ThisCallingStmt t1=new ThisCallingStmt(75);
		
		
				
	}
}

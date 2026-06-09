package module2;
class K3
{
	K3(int a,double b,char c)
	{
		this("Automation");
		System.out.println("Statement 1");
	}
	K3(String a)
	{
		System.out.println("Statement 2");
	}
}
class K2 extends K3
{
	K2(int a,double b)
	{
		super(10,20.98,'X');
		System.out.println("Statement 3");
	}
	K2()
	{
		this(100,20.76);
		System.out.println("Statement 4");
	}
}
public class SuperandthiscallingstmtMLL extends K2
{
	SuperandthiscallingstmtMLL(int a)
	{
		super();
		System.out.println("Statement 5");
	}
	SuperandthiscallingstmtMLL()
	{
		this(100);
		System.out.println("Statement 6");
	}
	public static void main(String[] args) 
	{
			new SuperandthiscallingstmtMLL();
	}
}

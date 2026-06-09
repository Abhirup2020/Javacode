package jvfirstprogram;
class B2
{
	void method4()
	{
		System.out.println("Login with Email id");
	}
}
public class MethodOverriding extends B2
{
	void method4()
	{
		System.out.println("Login with Mobile No");
	}
	public static void main(String[] args) 
	{
		MethodOverriding mo=new MethodOverriding();
		mo.method4();
		
	}
}

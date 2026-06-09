package module2;
class C3
{
	C3()        //this is cons
 	{
		System.out.println("Super 3");
	}
}
class C2 extends C3
{
	C2(int a)      //this is cons
	{
		System.out.println("Super 2");
	}
}
public class SuperCallingMultiLevelInheritance extends C2
{
	SuperCallingMultiLevelInheritance()       //this is cons
	{
		super(90);
		System.out.println("Super 1");
	}
	public static void main(String[] args) 
	{
		new SuperCallingMultiLevelInheritance();
	}
}

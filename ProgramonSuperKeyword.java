package jvfirstprogram;
class G2
{
	void method4()
	{
		System.out.println("Login is happneing with Email id");
	}
}
public class ProgramonSuperKeyword extends G2
{
	void method4()
	{
		super.method4();//super keyword
		System.out.println("Login is happneing with Mobile No");
	}
	public static void main(String[] args) 
	{
		ProgramonSuperKeyword sk=new ProgramonSuperKeyword();
		sk.method4();
		
	}
}

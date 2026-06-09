package jvfirstprogram;

public class CallMethdandConstrctor {
	
	CallMethdandConstrctor() //This is a constructor 
	{
	System.out.println("This is a constructor");
	}
	void add(int a, int b)
	{
		int c=a+b;
		System.out.println(c);
	}
	
	
	public static void main(String[] args) {
		CallMethdandConstrctor cmc=new CallMethdandConstrctor();
		cmc.add(23, 56);
		new CallMethdandConstrctor();
	}

}

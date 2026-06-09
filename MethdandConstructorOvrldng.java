package jvfirstprogram;

public class MethdandConstructorOvrldng {
	
	MethdandConstructorOvrldng() {
		System.out.println("Constructor is created");
	}
	 void add(int a, int b)
		{
			int c=a+b;
			System.out.println(c);
		}
	void add(int a,double b)
		{
			double c=a+b;
			System.out.println(c);
		}
	 void add(double a,double b)
		{
			double c=a+b;
			System.out.println(c);
		}	
	 public static void main(String[] args) 
		{
		 MethdandConstructorOvrldng a1=new MethdandConstructorOvrldng();
			a1.add(45, 74);
			a1.add(85, 96.6);
			a1.add(85.6, 96.6);
}


}
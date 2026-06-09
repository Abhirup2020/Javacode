package jvfirstprogram;

public class DiffVariableDeclaration {
	
	static int a=500;  //Global Variable
	int b=89;          //Global Variable or Instance Variable
	public static void main(String[] args) {
		int c=16;  // Local Variable 
		System.out.println("Print the local variable: " +c );
		DiffVariableDeclaration iv= new DiffVariableDeclaration();
		System.out.println("Print the instance variable: " +iv.b);
		System.out.println("Print the global variable:" +a);
		
	}

}

package jvfirstprogram;

public class StringMethodDemo {

	 public static void main(String[] args) {

	        String str = "Java Programming";

	        // 1. matches()
	        System.out.println("matches()");
	        boolean b1=str.matches("Java Programming");
	        System.out.println(b1);
	        System.out.println();
	        
	        // 2. replace(char, char)
	        System.out.println("replace(char, char)");
	        String result1 = str.replace('a', 'x');
	        System.out.println(result1);
	        System.out.println();

	        // 3. replace(CharSequence, CharSequence)
	        System.out.println("replace(CharSequence, CharSequence)");
	        String result2 = str.replace("Java", "Python");
	        System.out.println(result2);
	        System.out.println();

	        // 4. replaceAll(String regex, String replacement)
	        System.out.println("replaceAll(String regex, String replacement)");
	        String result3 = str.replaceAll("a", "@");
	        System.out.println(result3);
	    }
	}
package day7.java;

public class main {
	static {
		System.out.println("MAIN METHOD");
	}
	int a=25;
	static String s="haroon";
	
	public void method( String s) {
		System.out.println(s);
	}
	
	public static void smethod(int a) {
		System.out.println(a);
	}
	
	public static void main(String[] args) {
		
		main aa=new main();
		aa.method(s);
		main.s="haroon";
		aa.method(s);
		smethod(69);
	}

}

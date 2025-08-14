package day7.java;

public class mainm {
	int age;
	String name;
    Main(int age,String name)
	{
		this.age= age;
		this.name=name;
	}
	void display()
	{
		System.out.println(age+""+name);
	}
	public static void main(String[]args)
	{
	  String obj=new main(5,"Roshan");
	  obj.display()
	}
}

package day8;

public class multiple {
interface print
{
	void display();
}
interface Copy
{
	void show();
}
class Xerox implements print,Copy
{
	public void display()
	{
		System.out.println("Displaying");
	}
	public void show()
	{
		System.out.println("SHOWing");
	}
}
public class Multiple
{
public static void main(String[]args)
   {
	Xerox obj=new Xerox();
	obj.show();
	obj.display();
   }}

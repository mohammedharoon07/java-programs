package day8;

public class Interface {
interface Animal
{
	void Sound();
	default void run()
	{
		System.out.println("Running");
	}
    static void eat()
    {
    	System.out.println("Eating");
    }
}
class dog implements Animal
{
	public void Sound()
	{
		System.out.println("Bow");
	}
public class Main
{
public static void main(String[]args)
   {
	dog obj=new dog();
	obj.Sound();
   }}

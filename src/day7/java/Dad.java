package day7.java;

 class Dad
{
	void property()
	{
		System.out.println("House,Lands,money");
	}
}
class Son extends Dad
{
	void show()
	{
		System.out.println("Bike");
	}
}
public class kit
{
    public static void main(String[] args)
   {
	   Son obj=new Son();
	   obj.Property();
   }
}

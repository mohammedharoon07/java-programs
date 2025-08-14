package day7.java;

public class trip  
{
	String midtownhotel;
	String food;
	int price;
public static void main(String[]args)
   {
	trip obj=new trip();
	System.out.println(obj.midtownhotel);
	trip obj1=new trip();
	System.out.println(obj1.price);
	obj.price=80;
	obj.midtownhotel="chicken";
	System.out.println(obj.price);
	System.out.println(obj.midtownhotel);
   }}
	

	

   
	
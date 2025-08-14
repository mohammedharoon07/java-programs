package day7.java;

public class trips{
	String Location;
	String Food;
	int Price;
	
	public static void main(String[] args) {
		
	trips t1=new trips();;
	t1.Location="kozhikode";
	t1.Food="Mandi Biriyani";
	t1.Price=280;
	System.out.println(t1.Location);
	System.out.println(t1.Food);
	System.out.println(t1.Price);
	System.out.println("");

	trips t2=new trips();;
	t2.Location="thrissur";
	t2.Food="palampori";
	t2.Price=20;
	System.out.println(t2.Location);
	System.out.println(t2.Food);
	System.out.println(t2.Price);
	System.out.println("");
	
	trips t3=new trips();;
	t3.Location="seattle";
	t3.Food="rice";
	t3.Price=120;
	System.out.println(t3.Location);
	System.out.println(t3.Food);
	System.out.println(t3.Price);
	System.out.println("");
	}

}

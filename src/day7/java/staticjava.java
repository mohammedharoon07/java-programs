package day7.java;

public class staticjava {
    int rollno;
    String name;
    static String collegename;
    public void display(int rollno, String name) {
        System.out.println("Roll No: " + rollno + ", Name: " + name + ", College: " + collegename);
    }
    public static void main(String[] args) {
        staticjava obj = new staticjava();
        System.out.println(obj.rollno); 
        System.out.println(staticjava.collegename); 
        staticjava.collegename = "Mount";
        obj.display(55, "Akash");
        obj.display(56, "Git");
        obj.display(57, "Hut");
        obj.display(58, "Goku");
    }
}

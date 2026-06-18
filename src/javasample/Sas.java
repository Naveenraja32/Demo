package javasample;

import java.util.Scanner;

@SuppressWarnings("serial")
class Invalidageexception extends Exception{
	
	public Invalidageexception(String msg) {
		super(msg);
	}
}

public class Sas {
	String name;
	int age;
	void validate(String n,int a) throws Invalidageexception{
		
		if (a <=18) {
			throw new Invalidageexception("Age must be >18 for admission");
		}
		name = n;
		age =a ;
	}
	void dy() {
		System.out.println("Name: "+name+"\nAge: "+age);
	}
	
	public static void main(String[] args) {
		Sas s = new Sas();
		Scanner sa = new Scanner(System.in);
		System.out.println("Enter name: ");
		String name = sa.nextLine();
		System.out.println("Enter age: ");
		int age = sa.nextInt();
		try {
			s.validate(name,age);
			System.out.println("Admission successfully done!!");
			s.dy();
		}
		catch (Invalidageexception e) {
			System.out.println(e.getMessage());
		}
		
		sa.close();
		
	}

}

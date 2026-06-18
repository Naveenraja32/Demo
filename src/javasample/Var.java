package javasample;
import java.util.*;
public class Var {

	public static void main(String[] args) {
		Scanner  sa = new Scanner (System.in);
		int age = sa.nextInt();
		String name=sa.next();
		double salary=sa.nextDouble();
		System.out.println("Name: "+name);
		System.out.println("Age: "+age);
		System.out.println("Salary: "+salary);
		System.out.println("Welcome to java training, "+name);
		sa.close();
		
	}
}

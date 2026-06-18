package javasample;
import java.util.*;
public class Student {

	public static void main(String[] args) {
		Scanner sa = new Scanner(System.in);
		System.out.println("Enter a Name: ");
		String name = sa.next();
		System.out.println("Enter a Age: ");
		int age= sa.nextInt();
		System.out.println("Enter a City: ");
		String city = sa.next();
		System.out.println("Enter a CGPA: ");
		double cgpa = sa.nextDouble();
		System.out.println("Name: "+name);
		System.out.println("Age: "+age);
		System.out.println("City: "+city);
		System.out.println("CGPA: "+cgpa);
		sa.close();
		
		
	}

}

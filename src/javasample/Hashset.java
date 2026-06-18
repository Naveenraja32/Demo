package javasample;

import java.util.HashSet;
import java.util.Scanner;

public class Hashset {

	public static void main(String[] args) {
		Scanner sa = new Scanner(System.in);
		HashSet<String> hs = new HashSet<>();
		System.out.println("Enter No of Courses: ");
		int n = sa.nextInt();
		sa.nextLine();
		System.out.println("--Enter course Name---");
		for (int i = 0; i < n ; i++) {
			hs.add(sa.nextLine());
		}
		System.out.println("Courses Available");
		for (String string : hs) {
			System.out.println(string);
		}
		System.out.println(hs.size());
		System.out.println("Avail / Not Avail\nif it's remove it");
		System.out.println("Enter the Course: ");
		String c = sa.nextLine();
		if(hs.contains(c)) {
			System.out.println("Avail");
			hs.remove(c);
			System.out.println(hs.size());
			
		}
		else{
			System.out.println("Not Avail");
		}
		
		System.out.print("\nCourses Available after removal\n--------------------\n");
		for (String st : hs) {
			System.out.println(st);
		}
		System.out.println(1);

		
		sa.close();
	}

}

package javasample;

import java.util.ArrayList;
import java.util.Scanner;

public class Wrap {

	public static void main(String[] args) {
		ArrayList<Integer> marks = new ArrayList<>();
		Scanner sa = new Scanner(System.in);
		System.out.println("Enter a no: ");
		int n = sa.nextInt();
		System.out.println("--------");
		for (int i=0;i<n;i++) {
			marks.add(sa.nextInt());
		}
		marks.sort(null);
		System.out.println("Printing Values ");
		for (Integer mark : marks) {
			System.out.println(mark);
		}
		System.out.println("--------");
		int tl = 0;
		for (Integer mark : marks) {
			tl+=mark;
		}
		double avg = (double)tl/marks.size();
		System.out.println("Sum: "+tl);
		System.out.println("Avg: "+avg);
		System.out.println("Max: "+marks.getLast()+"\nMin: "+marks.getFirst());
		sa.close();
	}

}

package javasample;
import java.util.*;
public class Oe {

	public static void main(String[] args) {
		Scanner sa = new Scanner(System.in);
		System.out.println("Enter a no: ");
		int no = sa.nextInt();
		if (no%2==1) {
			System.out.println("The number "+no+" is Odd.");
		} else {
			System.out.println("The number "+no+" is Even.");
		}
		sa.close();
	}

}

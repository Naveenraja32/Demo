package javasample;
import java.util.*;
public class Vote {

	public static void main(String[] args) {
		Scanner sa = new Scanner(System.in);
		System.out.println("Enter the age: ");
		int age = sa.nextInt();
		if (age>=18) {
			System.out.println(age+" is eligible to vote");
		} else {
			System.out.println("Not eligible to vote.Comeback after "+(18-age)+" years");
		}
		sa.close();
	}

}

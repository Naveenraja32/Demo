package javasample;
import java.util.*;
public class Sample {
	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		int num = sc.nextInt();
		int rev = 0;
		int n=num;
		while(n!=0) {
			int rem = n%10;
			rev = rev*10+rem;
			n/=10;
		}
		if (num==rev) {
			System.out.println("no "+num +" is palindrome");
		}
		else {
			System.out.println("no "+num+" isn't palindrome");
		}
		sc.close();
	}

}

package javasample;
import java.util.*;
public class Balance {
	public static void main(String args[]) {
		Scanner sa = new Scanner(System.in);
		System.out.println("Enter amount to withdraw: ");
		int amt = sa.nextInt();
		int bal = 5000;
		if (amt<=bal) {
			System.out.println("Amount "+amt+" withdrawn successfully.\nThe current balance is "+(bal-amt)+".");
		}
		else {
			System.out.println("Insufficient Balance!");
		}
		sa.close();
	}
}

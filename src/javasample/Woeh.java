package javasample;

import java.util.Scanner;

public class Woeh {

	@SuppressWarnings({ "resource", "unused" })
	public static void main(String[] args) {
		Scanner sa = new Scanner(System.in);
		try {
			System.out.println("Enter Age: ");
			int age = sa.nextInt();
			if (age < 18) {
				throw new ArithmeticException("Age must >=18");
			}
			int arr[]=new int [3];
			System.out.println(arr[5]);
			int sal2 = Integer.parseInt("1000");
		}
//		catch (Exception e) {
//			System.out.println("Invalid Salary!");
//		}
		catch (NumberFormatException e) {
			System.out.println("Number Exception");
		}
		catch (IndexOutOfBoundsException e) {
			System.out.println("Out of index bound ");
		}
		 finally {
			System.out.println("Print it");
		}
		System.out.println("Employee Records!!!");
		sa.close();
	}

}

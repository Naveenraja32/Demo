package javasample;
import java.util.*;
public class Operators {

	public static void main(String[] args) {
		Scanner sa = new Scanner(System.in);
		int a=10,b=5;
		boolean id = true;
		System.out.println("Sum: "+(++a+b));
		System.out.println("Difference: "+(a-b++));
		System.out.println("Product: "+a*b);
		System.out.println("Average: "+a/b);
		System.out.println("e/o:"+a%2);
		System.out.println(a<=11);
		if (a<11 && id==true) {
			System.out.println("Agreed");
		}
		else {
			System.out.println("Not Agreed");
		}
		sa.close();
	}

}

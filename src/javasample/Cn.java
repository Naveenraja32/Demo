package javasample;
import java.util.*;
class Summa{
	int i;
	String n,d;
	public Summa(int i,String n,String d) {
		this.i=i;
		this.n=n;
		this.d=d;
	}
	void dy() {
		System.out.println("Id: "+i+"\nName: "+n+"\nDept: "+d+"\n--------");
	}
}
	
public class Cn {

	public static void main(String[] args) {
		ArrayList<Summa> std = new ArrayList<>();
		std.add(new Summa(1, "A", "A"));
		std.add(new Summa(2, "B", "A"));
		for (Summa summa : std) {
			summa.dy();
		}
		
//		for (String string : fruits) {
//			System.out.println("Fruits:"+string);
//		}
//		System.out.println(fruits.size());
//		System.out.println(fruits.addAll(2,fruits));
//		fruits.addFirst("Mango");
//		for (String str : fruits) {
//			System.out.println("Fruits:"+str);
//		}
	}

}

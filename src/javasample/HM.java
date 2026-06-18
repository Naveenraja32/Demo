
package javasample;
import java.util.*;

class Summa1{
	int i;
	String n,d;
	public Summa1(int i,String n,String d) {
		this.i=i;
		this.n=n;
		this.d=d;
	}
	void dy() {
		System.out.println("Id: "+i+"\nName: "+n+"\nDept: "+d+"\n--------");
	}
}
	
public class HM{

	public static void main(String[] args) {
		HashMap<Integer,Summa1> std = new HashMap<>();
		std.put(1,new Summa1(1, "A", "A"));
		std.put(2,new Summa1(2, "B", "A"));
		Summa1 s1= std.get(2);
		s1.dy();
//		for (Summa1 summa : std) {
//			summa.dy();
//		}
		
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

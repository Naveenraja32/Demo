package javasample;
import java.util.*;
public class Bill {

	public static void main(String[] args) {
		Scanner  sa = new Scanner (System.in);
		System.out.println("Enter a name: ");
		String name=sa.next();
		System.out.println("1.Bag/2.Watch/3.Shoes/4.Jewels");
		System.out.println("Enter the Product: ");
		int pd = sa.nextInt();
		String pdname="";
		int price=0;
		
		switch (pd){
		case 1:{
			price=2000;
			pdname="Bag";
			break;
			}
		case 2:{
			price=2500;
			pdname="Watch";
			break;
		}
		case 3:{
			price =3500;
			pdname="Shoes";
			break;
		}
		case 4:{
			price =5000;
			pdname="Jewels";
			break;
		}
		}
		System.out.println("Enter the no of product purchased: ");
		int no =sa.nextInt();
		int total= no*price;
		double dsct=0;
		if(total>=5000) {
			dsct=(0.4*total);
		}
		else if(total>=3000) {
			dsct=(0.3*total);
		}
		else if(total>=2500) {
			dsct=(0.2*total);
		}
		else if(total>=1500) {
			dsct=(0.1*total);
		}
		else {
			dsct=total;
		}
		double finalamt=total-dsct;
		System.out.println("----------Bill----------");
		System.out.println("Customer Name: "+name);
		System.out.println("The Product Purchased: "+pdname);
		System.out.println("The amt before dsct:"+total);
		System.out.println("The Discount amt for the product: "+dsct);
		System.out.println("The amt after dsct:"+finalamt);
		sa.close();
	}
}

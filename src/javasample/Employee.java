package javasample;
import java.util.*;
public class Employee {
	public static void main(String[] args) {
	Scanner  sa = new Scanner (System.in);
	E e1=new E(1,"Naveen",20000);
	E e2=new E(2,"Nallu",25000);
	e2.display();
	e1.display();
	sa.close();
	}

}

class E{
	int id;
	String name;
	double sal;
	public E(int id,String name,double sal) {
		this.id=id;
		this.name=name;
		this.sal=sal;
	}
	public void display() {
		System.out.println("Id:"+id+"\n"+"Name:"+name+"\n"+"Salary:"+sal);
		System.out.println("-------------------------------------------");
	}
}
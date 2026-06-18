package javasample;


class Emp2{
	int eid;
	String name;
	private double sal;
	public Emp2(int eid,String name,double sal) {
		this.eid=eid;
		this.name=name;
		setter(sal);
	}
	void setter(double sal) {
		if (sal>0) {
			this.sal=sal;
		} else {
			System.out.println("Invalid Salary!");
		}
	}
	double getter() {
		return sal;
	}
	void dy() {
		System.out.println("Eid: "+eid+"\n"+"Name: "+name+"\n"+"Salary: "+sal);
	}
}

public class Encapsulation {

	public static void main(String[] args) {
		Emp2 e = new Emp2(1,"Nallavan",50000);
		e.dy();
		System.out.println();
		System.out.println("Using getter: "+e.getter());
		
	}

}

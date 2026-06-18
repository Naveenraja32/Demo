package javasample;

abstract public class Abstract {
	int id;
	String name;
	double sal;
	public Abstract(int id,String name,double sal) {
		this.id=id;
		this.name=name;
		this.sal=sal;
	}
	
	abstract void work();
	public void dy() {
		System.out.println("Eid: "+id+"\n"+"Name: "+name+"\n"+"Salary: "+sal);
	}
	
	
	
	public static void main(String[] args) {
		D d = new D(1,"Nandha",50000);
		d.dy();
		d.work();
	}

}

class D extends Abstract{
	D(int id,String name,double sal){
		super(id,name,sal);
	}

	@Override
	void work() {
		System.out.println("Dev is coding");
	}
	
}




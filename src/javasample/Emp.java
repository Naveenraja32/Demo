package javasample;

class Emp1 {
	int id;
	String name;
	double sal;
	public Emp1(int id,String name,double sal) {
		this.id=id;
		this.name=name;
		this.sal=sal;
		
		}
	public void dy() {
		System.out.println("Id: "+id+"\n"+"Name: "+name+"\n"+"Salary: "+sal);
	}

}
class Dev extends Emp1{
	String lang;
	public Dev(int id,String name,double sal,String lang) {
		super(id,name,sal);
		this.lang=lang;
	}
	public void dy() {
		System.out.println("Id: "+id+"\n"+"Name: "+name+"\n"+"Salary: "+sal+"\n"+"Language: "+lang);
	}
}

class Tester extends Emp1{
	String tool;
	public Tester(int id,String name,double sal,String tool) {
		super(id,name,sal);
		this.tool=tool;
	}
	public void dy() {
		System.out.println("Id: "+id+"\n"+"Name: "+name+"\n"+"Salary: "+sal+"\n"+"Tool: "+tool);
	}
}

class Emp{
	public static void main(String[] args) {
		Emp1 e;
		e=new Dev(1,"Nallu",20000,"Java");
		e.dy();
		e=new Tester(1,"Nandhu",25000,"Selenium");
		e.dy();
	}
}

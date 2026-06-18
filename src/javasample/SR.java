package javasample;

import java.util.ArrayList;
import java.util.HashMap;
class Std{
	int i;
	String name,dept;
	public Std(int i,String name,String dept) {
		this.i=i;
		this.name=name;
		this.dept=dept;
	}
	void dy() {
		System.out.println("ID: "+i+"\nName:"+name+"\nDepartmnet: "+dept);
	}
}

public class SR {

	public static void main(String[] args) {
		ArrayList<Std> st1 =new ArrayList<>();
		HashMap<Integer,Std> st2 = new HashMap<>();
		st1.add(new Std(1,"Naveen","CSE"));
		st1.add(new Std(2,"Nallu","ECE"));
		for (Std st : st1) {
			st.dy();
			System.out.println("------------");
		}
		
		st2.put(3, new Std(3,"Navab","MECH"));
		st2.put(4, new Std(4,"Nandhu","EEE"));
		Std s = st2.get(4);
		s.dy();
		System.out.println("-----------");
	 	Std st3 = st2.remove(4);
	 	if(st3!=null) {
	 		System.out.println("Removed Successfully");
	 		st3.dy();
	 	}
	 	System.out.println("-----------");
		if(st2.containsKey(4)) {
			System.out.println("The Student with the ID is Successfully Found!!!");
		}
		else {
			System.out.println("The Student with the ID isn't Successfully Found!!!");
		}
		for (Std std1 : st2.values()) {
			std1.dy();
		}
		
		
		
		
	}

}

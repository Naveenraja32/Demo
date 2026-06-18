package javasample;
import java.util.*;
public class Report {

	public static void main(String[] args) {
		Scanner sa = new Scanner(System.in);
		int ts = 3,mrk =100;
		int t,e,m;
		System.out.println("Enter name: ");
		String name = sa.next();
		System.out.println("Enter rollno: ");
		int rno = sa.nextInt();
		System.out.println("Enter a marks for tamil :");
		t=sa.nextInt();
		System.out.println("Enter a marks for english :");
		e=sa.nextInt();
		System.out.println("Enter a marks for maths :");
		m=sa.nextInt();
		int tl=t+e+m;
		double avg = tl/ts*mrk;
		String rslt;
		char grade;
		if(t>=35&&e>=35&&m>=35) {
			rslt = "Pass";
		}
		else {
			rslt="Fail";
		}
		if(avg>=90) {
			grade='A';
		}
		else if(avg>=50){
			grade='B';
		}
		else if (avg>=35) {
			grade='C';
		}
		else {
			grade='F';
		}
		System.out.println("---------------Student Report Card----------------------");
		System.out.println("Roll no: "+rno);
		System.out.println("Name: "+name);
		System.out.println("Tamil marks: "+t);
		System.out.println("English marks: "+e);
		System.out.println("Maths marks: "+m);
		System.out.println("Total marks: "+tl);
		System.out.println("Avg marks: "+avg);
		System.out.println("Result: "+rslt);
		System.out.println("Grade: "+grade);
		System.out.println("--------------------------------------------------------");
		sa.close();
	}

}

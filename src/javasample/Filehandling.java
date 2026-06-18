package javasample;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

public class Filehandling {
	public static void main(String[] args) {
		try {
			File f = new File("data.txt");
			System.out.println(f.getAbsolutePath());
			int ch;
			FileWriter w = new FileWriter("data.txt");
			FileReader r = new FileReader("data.txt");
			
			w.write("Eid: 101\n");
			w.write("Name: A\n");
			w.write("Salary: 10000\n");
			w.close();
			while ((ch=r.read())!=-1) {
				System.out.print((char) ch);
			}
			r.close();
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
		System.out.println("Success");
		
	}

}

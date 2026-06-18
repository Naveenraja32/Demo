package javasample;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

public class Fht {

	public static void main(String[] args) {
		try {
			File f = new File("e.txt");
			System.out.println(f.getAbsolutePath());
			int ch;
			FileWriter w = new FileWriter("e.txt");
			FileReader r = new FileReader("e.txt");
			
			w.write("Rno: 101\nName: A\nAge : 18\n");
			w.write("Rno: 102\nName: B\nAge : 19\n");
			w.write("Rno: 103\nName: C\nAge : 20\n");
			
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

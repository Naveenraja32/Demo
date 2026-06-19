package javasample;

import java.io.*;

public class Studentbfr {

	public static void main(String[] args) {
		try {
			String s;
			BufferedWriter bfw = new BufferedWriter(new FileWriter("result.txt"));
			BufferedReader bfr = new BufferedReader(new FileReader("result.txt"));
			for (int i = 1; i < 11; i++) {
				bfw.write("Sid: " + (100 + i));
				bfw.newLine();
				bfw.write("Student: S" + i);
				bfw.newLine();
				if (i % 2 == 0) {

					bfw.write("Marks: 85");

				} else {
					bfw.write("Avail: 83");

				}
				bfw.newLine();
				bfw.newLine();
			}
			bfw.close();
			while ((s = bfr.readLine()) != null) {
				System.out.println(s);
			}
			bfr.close();
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
}

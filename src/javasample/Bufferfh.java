package javasample;

import java.io.*;

public class Bufferfh {

	public static void main(String[] args) {
		try {
			String s;
			BufferedWriter bfw = new BufferedWriter(new FileWriter("Etho.txt"));
			BufferedReader bfr = new BufferedReader(new FileReader("Etho.txt"));
			for (int i = 1; i < 11; i++) {
				bfw.write("Id: " + (100+i));
				bfw.newLine();
				bfw.write("Employee: E" + i);
				bfw.newLine();
				if (i % 2 == 0) {

					bfw.write("Avail: Yes");
					
				} else {
					bfw.write("Avail: No");
					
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

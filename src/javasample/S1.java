package javasample;

import java.util.*;

class Stdr {
	int id;
	String name, dept;

	public Stdr(int id, String name, String dept) {
		this.id = id;
		this.name = name;
		this.dept = dept;
	}

	void dy() {
		System.out.println("Id: " + id + "\nName: " + name + "\nDept: " + dept);
	}

}

public class S1 {
	public static void main(String[] args) {

		Scanner saa = new Scanner(System.in);
		ArrayList<Stdr> sa = new ArrayList<>();
		HashMap<Integer, Stdr> sh = new HashMap<>();
		int ch;
		do {
			System.out.println("1.Add/2.Dispay/3.Search/4.Remove\nEnter the choice: ");
			ch = saa.nextInt();
			saa.nextLine();
			
			switch (ch) {

			case 1: {
				int id;
				String name, dept;
				System.out.println("Enter no of Students:");
				int n = saa.nextInt();
				for (int i = 0; i < n; i++) {
					System.out.println("Enter id: ");
					id = saa.nextInt();
					System.out.println("Enter Name: ");
					name = saa.next();
					System.out.println("Enter Dept: ");
					dept = saa.next();
					Stdr o = new Stdr(id, name, dept);
					sa.add(o);
					sh.put(id, o);
					System.out.println("done");
				}
				break;
			}

			case 2: {
				if (sa.isEmpty()) {
					System.out.println("No Records");
				}
				else {
					for (Stdr stdr1 : sa) {
						stdr1.dy();
					}
				}
				
				break;
			}

			case 3: {
				System.out.println("Enter Id:");
				int sid = saa.nextInt();
				if (sh.containsKey(sid)) {
					System.out.println("Irukku");
					Stdr stdr2 = sh.get(sid);
					stdr2.dy();
				} else {
					System.out.println("Illa");
				}
			break;
			}

			case 4: {
				System.out.println("Enter Id:");
				int sid = saa.nextInt();
				Stdr o1 = sh.remove(sid);
				System.out.println("Removed");
				if (o1 != null) {
					o1.dy();
				}
				break;
			}
			
			default:
				System.out.println("Invalid");
				break;
			}
		} while (ch!=5);
	saa.close();
	}

}

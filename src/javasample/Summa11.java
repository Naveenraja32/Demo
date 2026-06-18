package javasample;

@SuppressWarnings("serial")
class Invalidsalexception extends Exception{
	public Invalidsalexception(String msg) {
		super(msg);
	}
}

public class Summa11 {
	static void validate(double sal) throws Invalidsalexception{
		if (sal <= 0) {
			System.out.println("Salary must be > 0");
		}
		
	}
	
	public static void main(String[] args) {
		try {
			validate(-10000);
		}
		catch (Invalidsalexception e) {
			System.out.println(e.getMessage());
		}
		
	}

}


package javasample;

public class Add {
	int a,b,c;
	public int  rslt(int a,int b) {
		return a+b;
	}
	public int  rslt(int a,int b,int c) {
		return a+b+c;
	}
	public static void main(String[] args) {
		Add a=new Add();
		System.out.println(a.rslt(2, 3));
		System.out.println(a.rslt(2, 3,5));
		
	}

}

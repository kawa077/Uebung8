package h1;

public class H1_main {
	public static void main(String[] args) {
		Bruch b=new Bruch(96,27);
		Bruch b2= new Bruch (96,27);
//		int test = b.ggt(b.zaehler, b.nenner);
//		System.out.println(test);
		b.shorten();
		System.out.println(b.zaehler+", "+ b.nenner);
		System.out.println(b.hasSameValueAs(b2));
	}

}

package h1;

public class Bruch {
	int zaehler;
	int nenner;
	public Bruch(int zaehler, int nenner){
		this.zaehler=zaehler;
		this.nenner=nenner;
	}
	private int ggt(int x, int y) {
		if (x<0) x=-x;
		if (y<0) y=-y;
		int a=x;
		int b=y;
		
		if (b>a) { //a=2 b=5
			a=a+b; //a=7 b=5
			b=a-b; //a=7 b=2
			a=a-b; //a=5 b=2
		}
		
		int rest;
		
		while (b!=0){
			rest=a%b; //a=96 b=27 rest=15
			a=b; // a=27 b=27 rest=15
			b=rest; //a=27 b=15 rest=15 wiederholt
		}
		return a;
	}
	public void shorten() {
			int teiler  =  ggt(zaehler, nenner);
			nenner = nenner / teiler;
			zaehler = zaehler / teiler;
	}
	public boolean hasSameValueAs(Bruch b) {
		int teiler1 = ggt(this.zaehler, this.nenner);
	    int teiler2 = ggt(b.zaehler, b.nenner);

	    int z1 = this.zaehler / teiler1;
	    int n1 = this.nenner / teiler1;
	    
	    int z2 = b.zaehler / teiler2;
	    int n2 = b.nenner / teiler2;
	    
	    return z1 == z2 && n1 == n2;
	}

}

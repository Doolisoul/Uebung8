package h1;

public class Bruch {
	int zaehler = 0;
	int nenner = 0;
	
	public Bruch(int zaehler, int nenner) {
		this.zaehler = zaehler;
		this.nenner = nenner;
	}
	
	private int ggT(int x, int y) {
		int teiler = 1;
		int max;
		int min;
		int copy;
		
		if (y < 0) y = y * -1;
		if (x < 0) x = x * -1;
		
		if (x<y) {
			max = y;
			min = x;
		}
		else {
			max = x;
			min = y;
		}
		
		if (max ==0 || min ==0) return 0;
		
		if (max % min == 0) teiler = min;
		
		while (max % min != 0) {
				copy = max;
				max = min;
				min = copy % min; 
		}
		
		teiler = min;
		return teiler;
	}
	
	public void shorten() {
		int teiler = ggT(zaehler,nenner);
		zaehler = zaehler / teiler;
		nenner = nenner / teiler;
	}
	
	public boolean hasSameValueAs(Bruch b) {
		b.shorten();
		if (this.zaehler == b.zaehler && this.nenner == b.nenner) return true;
		else return false;
	}

}

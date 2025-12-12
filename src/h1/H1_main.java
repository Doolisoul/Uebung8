package h1;

public class H1_main {
	public static void main(String[] args) {
		Bruch a = new Bruch(5,3);
		Bruch c = new Bruch(15,9);
		a.shorten();
		boolean u = a.hasSameValueAs(c);
		System.out.println(u);
	}
	

}

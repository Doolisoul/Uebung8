package h2;

public class SimpleList {
	Node head;
	
	public SimpleList() {
		Node n = new Node(Integer.MIN_VALUE);
		this.head = n;	
	}
	
	public Node getFirst() {
		if (head.value  == Integer.MIN_VALUE) return null;
		else return head.next;
	}
	public Node getLast() {
		Node weiter = head;
		do {
			if (weiter.next == null) return weiter;
			weiter = weiter.next;
		} while (weiter.next != null);
		return weiter;
	}
	
	public void append(int newValue) {
		Node v = new Node(newValue);

		if (head.next == null) head.next = v;
		else getLast().next = v;
	}
	public Node findFirst(int value) {
		Node zeiger = head;
		while (zeiger.value != value) {
			if (zeiger.next == null) return null;
			else zeiger = zeiger.next;
		}
		return zeiger;
	}
	
	public boolean insertAfter(int preValue, int newValue) {
		Node g = new Node(newValue);
		
		if (findFirst(preValue) == null) return false;
		else {
			g.next = findFirst(preValue).next;
			findFirst(preValue).next = g;
		return true;
		}
	}
	
	public boolean delete(int value) {
		Node zeiger = head;
		if (findFirst(value) ==null) return false;
		else if (value == Integer.MIN_VALUE) return false;
		else { 
			while (zeiger.next != findFirst(value)) {
				zeiger = zeiger.next;
			}
			zeiger.next = findFirst(value).next;
			return true;
			
		}
	}
	public void print() {   // Zum testen
		Node zeiger = head;
		while (zeiger.next != null) {
			System.out.println(zeiger.value);
			zeiger = zeiger.next;
		}
		System.out.println(zeiger.value);
	}

}






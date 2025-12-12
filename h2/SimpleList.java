package h2;

public class SimpleList {
	Node head;
	
	public SimpleList() {
		this.head=new Node(Integer.MIN_VALUE);
	}
	public Node getFirst() {
		return head.next;
	}
	public Node getLast() {
		if (head.next == null){
			return null;
		}
		Node temp=head.next;
		while (temp.next != null) {
			temp=temp.next;
		}
		return temp;
	}
	public void append(int newValue) {
		Node newNode = new Node(newValue);
		if (head.next == null){
			head.next=newNode;
			return;
		}
		Node last= getLast();
		last.next=newNode;
	}
	
	public Node findFirst(int value) {
		Node jet=head.next;
		while (jet!= null) {
			if (jet.value==value) {
				return jet;
			}
			jet=jet.next;
		}
		return null;
	}
	public boolean insertAfter(int preValue, int newValue) {
			Node pre=findFirst(preValue);
			if (pre==null) {
				return false;
			}
			Node newNode = new Node(newValue);
			newNode.next=pre.next;
			pre.next=newNode;
			return true;
	}
	public boolean delete(int value) {
		Node prev=head;
		Node jet=head.next;
		
		while (jet !=null){
			if (jet.value==value) {
				prev.next=jet.next;
				jet.next=null;
				return true;
			}
			prev=jet;
			jet=jet.next;
		}
		return false;
	}
	public void printList() {
		 Node current = head.next;

	     while (current != null) {
	         System.out.print(current.value + " ");
	         current = current.next;
	      }
	      System.out.println();
	 }
	

}

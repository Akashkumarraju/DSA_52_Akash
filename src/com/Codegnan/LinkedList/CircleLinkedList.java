package com.Codegnan.LinkedList;

public class CircleLinkedList {
	int val;
	CircleLinkedList next;
	public CircleLinkedList(int x) {
		this.val=x;
	}
	public static void main(String args[]) {
		CircleLinkedList l1=new CircleLinkedList(23);
		CircleLinkedList l2=new CircleLinkedList(53);
		CircleLinkedList l3=new CircleLinkedList(78);
		CircleLinkedList l4=new CircleLinkedList(28);
		
		l1.next=l2;
		l2.next=l3;
		l3.next=l4;
		l4.next=l1;
		
		CircleLinkedList head=l1;
		CircleLinkedList temp=head;
		do {
			System.out.println(temp.val+" ");
			temp=temp.next;
			
		}while(temp!=head);
		
	}

}

package com.Codegnan.LinkedList;

public class DoubleTraverse {
	
	public void traversAtBeg(DoubleLinkedList node) {
		while(node.prev!=null) {
			node=node.prev;
		}
		//print the values from the begining
		while(node!=null) {
			System.out.println(node.val+" ");
			node=node.next;
		}
		System.out.println();
	}
	//traverse at end
	public void traversAtEnd(DoubleLinkedList node) {
		while(node.next!=null) {
			node=node.next;
		}
		while(node!=null) {
			System.out.println(node.val+" ");
			node=node.prev;
		}
		System.out.println();
	}
	public static void main(String[] args) {
		DoubleLinkedList d1=new DoubleLinkedList(3);
		DoubleLinkedList d2=new DoubleLinkedList(31);
		DoubleLinkedList d3=new DoubleLinkedList(39);
		DoubleLinkedList d4=new DoubleLinkedList(63);
		
		d1.next=d2;
		d2.prev=d1;
		
		d3.next=d4;
		d4.prev=d3;
		
		DoubleTraverse dt=new DoubleTraverse();
		dt.traversAtBeg(d2);
		
		System.out.println();
		
		dt.traversAtEnd(d4);
		

		
		
	}

}

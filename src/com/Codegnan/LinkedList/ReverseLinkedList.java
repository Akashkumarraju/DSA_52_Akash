package com.Codegnan.LinkedList;

public class ReverseLinkedList {
	public ListNode rever(ListNode head) {
		//edge cases
		if(head==null) {
			return null;
		}
		if(head.next==null) {
			return head;
		}
		//take two pointers to iterate
		ListNode preNode=null;
		ListNode curNode=head;
		
		//condition to iterate
		while(curNode!=null) {
			ListNode nextNode=curNode.next;
			curNode.next=preNode;
			preNode=curNode;
			curNode=nextNode;
		}
		head=preNode;
		return head;
		
	}
	
	//travser logic
	public void traverse(ListNode head) {
		ListNode ptr=head;
		while(ptr!=null) {
			System.out.print(ptr.val+" ");
			ptr=ptr.next;
		}
	}
	public static void main(String[] args) {
		ListNode l1=new ListNode(67);
		ListNode l2=new ListNode(48);
		ListNode l3=new ListNode(78);
		ListNode l4=new ListNode(90);
		
		l1.next=l2;
		l2.next=l3;
		l3.next=l4;
		l4.next=null;
		
		ReverseLinkedList r=new ReverseLinkedList();
		ListNode head=l1;
		System.out.println("Before reverse");
		r.traverse(head);
		
		System.out.println();
		head=r.rever(head);
		System.out.println("After reverse");
		r.traverse(head);

	}
	

}

package com.Codegnan.LinkedList;

public class DeletAtBegining {
	 public ListNode deletAtBeg(ListNode head) {
		 head=head.next;
		 return head;
	 }
	 public void traverse(ListNode head) {
		 ListNode temp=head;
		 while(temp!=null) {
			 System.out.println(temp.val+" ");
			 temp=temp.next;
		 }
	 }
	 public static void main(String[] args) {
		ListNode l1=new ListNode(78);
		ListNode l2=new ListNode(60);
		ListNode l3=new ListNode(55);
		ListNode l4=new ListNode(89);
		l1.next=l2;
		l2.next=l3;
		l3.next=l4;
		l4.next=null;
		
		DeletAtBegining db=new DeletAtBegining();
		
		System.out.println("Before Deletion");
		
	}

}

package com.Codegnan.LinkedList;

public class InsertingCase {

    public ListNode insertAtBeg(ListNode head, int valToInsert) {
        ListNode newNode = new ListNode(valToInsert);
        newNode.next = head;
        return newNode;
    }
    public ListNode insertAtPos(ListNode head, int valToInsert, int pos) {
    	ListNode newNode=new ListNode(valToInsert);
    	ListNode ptr=head;
    	for(int i=0;i<pos;i++) {
    		ptr=ptr.next;
    	}
    	newNode.next=ptr.next;
    	ptr.next=newNode;
    	return head;
    }

    public void traverse(ListNode head) {
        ListNode temp = head;

        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
      }

    public static void main(String args[]) {

        ListNode l1 = new ListNode(34);
        ListNode l2 = new ListNode(23);
        ListNode l3 = new ListNode(67);
        ListNode l4 = new ListNode(89);

        l1.next = l2;
        l2.next = l3;
        l3.next = l4;
        l4.next=null;
    
        InsertingCase ic = new InsertingCase();

        System.out.println("Before insertion:");
        ListNode head=l1;
        ic.traverse(head);

       System.out.println();
       head=ic.insertAtBeg(head, 11);
       System.out.println("After inserting value at beg");
       ic.traverse(head);
       
       System.out.println("Inserting at perticular position");
       ic.insertAtPos(head, 55, 3);
       System.out.println();
       ic.traverse(head);
        
       
    }
}
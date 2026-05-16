package com.Codegnan.stack;

import com.Codegnan.LinkedList.ListNode;

public class LinkedListByStack {
	ListNode head;
	public LinkedListByStack() {
		head=null;
	}
	public void push(int value) {
		ListNode node=new ListNode(value);
		node.next=head;
		head=node;
	}
	public int pop() {
		int number=head.val;
		head=head.next;
		return number;
	}
	public int peek() {
		return head.val;
	}
	public boolean isEmpty() {
		return head==null;
	}
	public static void main(String args[]) {
		LinkedListByStack stack=new LinkedListByStack();
		stack.push(67);
		stack.push(68);
		stack.push(69);
		stack.push(70);
		System.out.println(stack.peek());
		stack.pop();
		System.out.println(stack.peek());
	
	}

}

package com.queue;

import java.util.ArrayDeque;
import java.util.Deque;

public class DOUBQUEUE {
	public static void main(String[] args) {
		Deque <Integer> q=new ArrayDeque<Integer>();
		q.addFirst(1);
		q.addLast(3);
		q.addFirst(56);
		q.addLast(66);
		System.out.println("Inserted Element:"+q);
		System.out.println("Peek the element:"+q.peekFirst());
		System.out.println("Peek element from last:"+q.peekLast());
		q.removeFirst();
		q.removeLast();
		System.out.println("Peek the element 1:"+q.peekFirst());
		System.out.println("Peek element from last 1:"+q.peekLast());
		q.addFirst(88);
		q.addLast(83);
		System.out.println("-----dequeu element---");
		for(int num:q) {
			System.out.println(num+" ");
		}
	}

}

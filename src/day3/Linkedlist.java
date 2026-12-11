package day3;

import java.util.*;

public class Linkedlist {

	public static void main(String[] args) {
		LinkedList<Integer> a=new LinkedList<>();
		LinkedList<Integer> b=new LinkedList<>();
		a.add(10);
		a.add(20);
		a.add(0,1);
		a.add(1,2);
		a.set(0,11);
		b.add(22);
		a.addAll(b);
		a.sort(null);   
		a.addFirst(99);
		a.addLast(999);
		System.out.println(a.lastIndexOf(a));
		System.out.println(a.get(0));
		System.out.println(a.getFirst());
		System.out.println(a.getLast());
		System.out.println(a.add(30));
		System.out.println(a.size());
		System.out.println(a);
	}
}

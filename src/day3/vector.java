package day3;

import java.util.*;
import java.util.Vector;

public class vector {
	public static void main(String[] args) {
		Vector<Integer> a=new Vector<>();
		Vector<Integer> b=new Vector<>();
		a.add(10);
		a.add(20);
		a.add(0,1);
		a.add(1,2);
		a.set(0,11);
		b.add(22);
		a.remove(0);
		a.remove(Integer.valueOf(0));
		a.sort(null);
		//a.clear();
		a.capacity();
		a.addAll(b);
		System.out.println(a.contains(20));
		System.out.println(a.indexOf(2));
		System.out.println(a.get(1));
		System.out.println(a.size());
		System.out.println(a.elementAt(0));
		System.out.println(a.firstElement());
		System.out.println(a.lastElement());
		System.out.println(a);
}
}

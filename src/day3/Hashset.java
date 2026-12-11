package day3;

import java.util.*;

public class Hashset {

	public static void main(String[] args) {
		HashSet<Integer> a=new HashSet<>();
		HashSet<Integer> b=new HashSet<>();
		a.add(2);
		a.add(4);
		a.add(6);
		b.add(3);
		b.add(5);
		b.add(7);
		b.add(4);
		a.addAll(b);
		System.out.println(a);
		System.out.println(b);
		
		
		
		
		
	}
}

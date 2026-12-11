package day3;
import java.util.*;
public class Arraylist {

	public static void main(String[] args) {
		ArrayList<Integer> a=new ArrayList<>();
		ArrayList<Integer> b=new ArrayList<>();
		a.add(0);
		a.add(10);
		a.add(20);
		a.add(30);
		a.add(0,5);
		a.set(1, 99);
		//a.addFirst(11);
		a.remove(0);
		a.remove(Integer.valueOf(0));
		b.add(100);
		b.add(200);
		a.addAll(b);
		a.sort(null);
		a.removeAll(b);
		a.clear();
		System.out.println(a.contains(20));
		System.out.println(a.indexOf(0));
		System.out.println(a.add(60));
		System.out.println(a.get(0));
		System.out.println(a.size());
		System.out.println(a);
		//System.out.println(a.reversed());
	}

}


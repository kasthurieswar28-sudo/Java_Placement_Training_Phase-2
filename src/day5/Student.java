package day5;

public class Student {
	String name;
	int age;
	String branch;
	public static void main(String[] args) {
		Student s1=new Student();
		s1.name="Eswar";
		s1.age=19;
		s1.branch="CSE-CC";
		System.out.println("Name :"+s1.name);
		System.out.println("Age :"+s1.age);
		System.out.println("Branch :"+s1.branch);
		System.out.println("---------------");
		Student s2=new Student();
		s2.name="Ram";
		s2.age=19;
		s2.branch="CSE";
		System.out.println("Name :"+s2.name);
		System.out.println("Age :"+s2.age);
		System.out.println("Branch :"+s2.branch);
	}
}

package day7;

public class Fabnocii {
	static int fab(int n) {
		if(n==0 || n==1) {
			return n;
		}
		return fab(n-1)+fab(n-2);
	}
	public static void main(String[] args) {
//		int first=0;
//		int second=1;
//		for(int i=0;i<10;i++) {
//			int temp=first+second;
//			System.out.println(first+" ");
//			first=second;
//			second=temp;
//		}
		System.out.println(fab(3));
	}
}

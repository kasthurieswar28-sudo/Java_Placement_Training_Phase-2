package day7;

public class ReverseArray {
	static void print(int[]a,int i) {
		if(i<0) {
			return;
		}
		System.out.println(a[i]+" ");
		print (a,i-1);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] a= {2,3,4,5};
		print(a,a.length-1);
	}
}

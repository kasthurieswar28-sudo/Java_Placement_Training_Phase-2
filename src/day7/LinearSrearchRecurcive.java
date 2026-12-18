package day7;

public class LinearSrearchRecurcive {
	static int linear_search(int [] a,int i,int target) {
		if(i==a.length) return 0; 
		if(a[i]==target) {
			return i;
		}
		 return linear_search(a,i+1,target);
	}
	
	public static void main(String[] args) {
		int [] a= {1,2,3,4,5};
		System.out.println(linear_search(a,0,2));
	}
}

package day7;

public class Using_Recursion {
//	static int count=0;
//	static void method(int n) {
//		System.out.println(count);
//		count++;
//	    if(count<=n) {
//		method(n);
//	 }
// }
//	public static void main(String[] args) {
//		method(10);
		
		
	
		//return recursive (1-n) true(call method)
	
//	    static int count=1;
//		static int method(int n) {
//			System.out.println(count);
//			count++;
//			if(count<=n) {
//				method(n);
//		}
//			 return 0;
//	}
//		public static void main(String[] args) {
//			method(10);
	
	//sum of numbers without loop
	
//	static int count=1;
//	static int sum=0;
//	static int sum(int n) {
//		if(count>n) {
//			return sum;
//		}
//		sum=sum+count;
//		count++;
//		return sum(n);
//	}
//		public static void main(String[] args) {
//		System.out.println(sum(5));
//	}
	
	
	static int product=1;
	static int factorial(int n) {
     	if(n>=1) {
			product=product*n;
			product=factorial(n-1);
     	}
		return product;
	}
		public static void main(String[] args) {
		System.out.println(factorial(5));
	}
	
}

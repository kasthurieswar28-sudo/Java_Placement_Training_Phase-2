package day7;

public class printOddNumber {
	static int even(int n) {
     	if(n<=0) {
     		return 0;	
     	}
     	even(n-1);
     		if(n%2!=0) {
     			System.out.println(n);
     		}
		return 0;
	}
		public static void main(String[] args) {
		even(10);
	}
}

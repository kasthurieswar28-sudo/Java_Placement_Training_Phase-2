package day7;

public class MultipicationTable {
	static int table(int n,int i) {
		if(i>10) {
			return 0;
		}
		System.out.println(n+"x"+i+ "="+(i*n));
		table(n,i+1);
		return 0;
	}
	public static void main(String[] args) {
		table(5,1);
	}
}

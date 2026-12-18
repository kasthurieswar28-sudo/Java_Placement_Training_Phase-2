package day7;
import java.util.ArrayList;
import java.util.List;

public class PrintBinaryCodes {
	static List<String> build(int n){
		List<String> ans=new ArrayList<>();
			ans.add("");
			for(int i=0;i<n;i++) {
				List<String> next=new ArrayList<>();
				for(String s:ans) {
					for( char c:"01".toCharArray()) {
						next.add(s+c);
						ans=next;
					}
				}
			}
			return ans;
		}
	public static void main(String[] args) {
		int n=3;
		System.out.println(build(n));

	}
}

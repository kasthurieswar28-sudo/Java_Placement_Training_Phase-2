package day4;

public class stringProblems {

	public static void main(String[] args) {
		String s="hello";
//		String result="";
//		for(int i=s.length()-1;i>=0;i--) {
//			result+=s.charAt(i);
//		}
//		System.out.println(result);
		char[] ch=s.toCharArray();
		int left=0;
		int right=s.length()	-1;
		while(left<right) {
			char temp=ch[left];
			ch[left++]=ch[right];
			ch[right--]=temp;
		}
		System.out.println(new String(ch));
	}
}


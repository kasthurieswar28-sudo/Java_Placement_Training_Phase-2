package day6;
import java.util.Stack;

public class removeAdjecentElements {
	static String removeDuplicates(String text) {
		Stack <Character>st=new Stack<>();
		for(char c:text.toCharArray()) {
			if(!st.isEmpty() && st.peek()==c) {
				st.pop();	
			}
			else {
				st.push(c);
			}
		}
	StringBuilder sb=new StringBuilder();
			for(char i:st) {
				sb.append(i);
			}	
			return sb.toString();
}
    public static void main(String[] args) {
	System.out.println(removeDuplicates("abbaca"));
}
}//20,1047,682,844,1544,233,

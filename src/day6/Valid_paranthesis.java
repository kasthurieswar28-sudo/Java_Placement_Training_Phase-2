package day6;
import java.util.Stack;

public class Valid_paranthesis {
	static boolean isvalid(String text) {
		Stack<Character> st=new Stack<>();
		for(char c:text.toCharArray()) {
			if(c=='('||c=='{'||c=='[') {
				st.push(c);
			}
			else {
				if(st.isEmpty()) {
					return false;
				}
				char open=st.pop();
				if(c==')'&&open!='(') return false;
				if(c==']'&&open!='[') return false;
				if(c=='}'&&open!='{') return false;
			}
		}
		return st.isEmpty();
	}
	public static void main(String[] args) {
		System.out.println(isvalid("([])"));
	}

}

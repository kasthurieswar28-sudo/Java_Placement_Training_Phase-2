

package day4;

public class stringBuffer {
    public static void main(String[] args) {

        StringBuffer sb = new StringBuffer("JavaProgramming");

        // 1. append()
        sb.append(" Language");
        System.out.println("Append: " + sb);

        // 2. delete()
        sb.delete(4, 15);
        System.out.println("Delete: " + sb);

        // 3. deleteCharAt()
        sb.deleteCharAt(4);
        System.out.println("DeleteCharAt: " + sb);

        // 4. insert()
        sb.insert(4, "Code");
        System.out.println("Insert: " + sb);

        // 5. replace()
        sb.replace(4, 8, "Program");
        System.out.println("Replace: " + sb);

        // 6. reverse()
        sb.reverse();
        System.out.println("Reverse: " + sb);

        // 7. setCharAt()
        sb.setCharAt(0, 'J');
        System.out.println("SetCharAt: " + sb);

        // 8. substring()
        System.out.println("Substring: " + sb.substring(0, 4));

        // 9. indexOf()
        System.out.println("IndexOf: " + sb.indexOf("m"));

        // 10. lastIndexOf()
        System.out.println("LastIndexOf: " + sb.lastIndexOf("a"));

    }
}
  

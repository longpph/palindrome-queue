import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;


public class Palindrome {
    public static boolean isPalindrome(String text) {
        text = text.replace("\\s+","");
        Queue<Character> queue = new LinkedList<>();
        Stack<Character> stack = new Stack<>();

        for(char c : text.toCharArray()) {
            queue.offer(c);
            stack.push(c);
        }

        while(!queue.isEmpty()) {
            if(!queue.poll().equals(stack.pop())) {
                return false;
            }
        }
        return true;
    }

    public static void main (String[] args) {
        String s1 = "Able was I ere I saw Elba";
        String s2 = "Hello";
        String s3 = "madam";

        System.out.println(s1 + " -> " + isPalindrome(s1));
        System.out.println(s2 + " -> " + isPalindrome(s2));
        System.out.println(s3 + " -> " + isPalindrome(s3));
    }
}

import java.util.Stack;
import java.util.Scanner;
public class Main{

    public static int longestValidParantheses(String s){
        Stack<Integer> stack = new Stack<>();
        stack.push(-1);
        int maxLength = 0;
        for(int i=0; i<s.length(); i++){
            if (s.charAt(i) == '(') {
                stack.push(i);
            } else{
                stack.pop();
                if(stack.isEmpty()){
                    stack.push(i);
                } else{
                    int length = i - stack.peek();
                    maxLength = Math.max(maxLength, length);
                }
            }
        }
        return maxLength;
    }
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter parantheses: ");
    String s = sc.nextLine();
    int result = longestValidParantheses(s);
    System.out.println("longest Valid Parantheses length: " +result);
    sc.close();
    }
}    

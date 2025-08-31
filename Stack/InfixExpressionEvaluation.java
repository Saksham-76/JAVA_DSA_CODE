package Stack;
import java.util.*;
public class InfixExpressionEvaluation {
    static int calculate(int a, int b, char curr){
        if(curr == '^') return (int)Math.pow((double)b,(double)a);
        else if(curr == '/') return b/a;
        else if(curr == '*') return b*a;
        else if(curr == '+') return b+a;
        else return b-a;
    }
    public static int presidence(char c){
        if(c == '^') return 3;
        else if(c == '/' || c == '*') return 2;
        else if(c == '+' || c == '-') return 1;
        else return -1;
    }

    public static int infixEvaluation(String str){
        Stack<Integer> nums = new Stack<>();
        Stack<Character> op = new Stack<>();
        int n = str.length();
        for(int i=0; i<n; i++){
            char curr = str.charAt(i);
            if(curr >= '0' && curr <= '9'){
                nums.push(curr-'0');
            }else{
                if(curr == '('){
                    op.push(curr);
                }else if(curr == ')'){
                    while(!op.isEmpty() && op.peek() != '('){
                        int x = calculate(nums.pop(), nums.pop(), op.pop());
                        nums.push(x);
                    }
                    if(!op.isEmpty()) op.pop();
                }else {
                    while(!op.isEmpty() && (presidence(curr) < presidence(op.peek()))){
                        int x = calculate(nums.pop(), nums.pop(), op.pop());
                        nums.push(x);
                    }
                    op.push(curr);
                }
            }
        }
        while(!op.isEmpty()){
            int x = calculate(nums.pop(), nums.pop(), op.pop());
            nums.push(x);
        }
        return nums.peek();

    }
    public static void main(String[] args) {
        String str = "1+(2*(3-1)+2)";
        System.out.println(infixEvaluation(str));
    }
}

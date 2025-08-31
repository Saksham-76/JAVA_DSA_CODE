package Stack;
import java.util.Stack;
public class PostfixExpressionEvalution {

    static int calculate(int a, int b, char curr){
        if(curr == '^'){
            return (int)Math.pow((double)b,(double)a);
        }
        else if(curr == '/') return b/a;
        else if(curr == '*') return b*a;
        else if(curr == '+') return b+a;
        else return b-a;
    }

    static int prefixEvaluation(String str){
        Stack<Integer> s = new Stack<>();
        int n = str.length();
        for(int i=0; i<n; i++){
            char curr = str.charAt(i);
            if(curr >= '0' && curr <= '9'){
                s.push(curr - '0');
            }else{
                int x = calculate(s.pop(), s.pop(), curr);
                s.push(x);
            }
        }
        return s.peek();
    }
    public static void main(String[] args) {
        
        String str = "231*+9-";
        System.out.println(prefixEvaluation(str));
    }
}

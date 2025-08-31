package Stack;
import java.util.*;
public class InfixToPostfixConversion {
    public static int priority(char c){
        if(c == '^') return 3;
        else if(c == '/' || c == '*') return 2;
        else if(c == '+' || c == '-') return 1;
        else return -1;
    }

    public static String convertInfixToPostfix(String str){
        Stack<Character> s = new Stack<>();
        StringBuilder ans = new StringBuilder("");
        int i=0;
        int n = str.length();
        while(i<n){
            char curr = str.charAt(i);
            if((curr >= 'A' && curr <= 'Z') || (curr >= 'a' && curr <= 'z') || (curr >= '1' && curr <= '9')){
                ans.append(curr);
            }else if(curr == '('){
                s.push(curr);
            }
            else if( curr == ')'){
                while(!s.isEmpty() && s.peek() != '('){
                    ans.append(s.pop());
                }
                s.pop();
            }else{
                if(s.isEmpty() || s.peek() == '(') s.push(curr);
                else if(priority(curr) >= priority(s.peek())){
                    s.push(curr);
                }else{
                    while(!s.isEmpty() && (priority(curr) < priority(s.peek()))){
                        ans.append(s.pop());
                    }
                    s.add(curr);
                }
            }
            i++;
        }
        while(!s.isEmpty()){
            ans.append(s.pop());
        }
        return ans.toString();
    }
    public static void main(String[] args) {
        String str = "a+b*(c^d-e)";
        String ans = convertInfixToPostfix(str);
        System.out.println(ans);
    }
}

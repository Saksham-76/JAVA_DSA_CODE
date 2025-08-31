package Stack;
import java.util.Stack;

public class MinStackImplimentation {
    
    // public MinStack() {
        
    // }
    Stack<Integer> s = new Stack<>();
    int min = Integer.MIN_VALUE;
    
    public void push(int val) {
        if(s.isEmpty()){
            s.push(val);
            min = val;
            return;
        }
        if(min <= val){
            s.push(val);
        }else{
            s.push(2*val - min);
            min = val;
        }

    }
    
    public void pop() {
        if(s.isEmpty()) return;
        if(min <= s.peek()) s.pop();
        else{
            int x = s.peek();
            min = 2 * min - x;
            s.pop();
        }
    }
    
    public int top() {
        if(s.isEmpty()) return -1;
        if(min >= s.peek()){
            return s.peek();
        }
        else{
            return min;
        }
        
    }
    
    public int getMin() {
        return min;
    }
    public static void check(long i){
        System.out.println("Okay");
    }
    public static void main(String[] args) {
        int i = 5;
        long l = 4;
        l=i;
        check(i);
        System.out.println(i==l);   
    }
}

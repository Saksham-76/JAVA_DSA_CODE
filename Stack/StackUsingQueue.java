package Stack;
import java.util.LinkedList;
import java.util.Queue;
public class StackUsingQueue {
    static class StackQueue{
        Queue<Integer> q = new LinkedList();
        static int size = 0;
        void push(int data){
            if(size == 0){
                q.add(data);
                size++;
                return;
            }
            q.add(data);
            size++;
            int i=0;
            while(i<size){
                q.add(q.remove());
                i++;
            }
        }

        int pop() throws Exception{
            if(size == 0) throw new Exception("Stack is Empty");
            size--;
            return q.remove();
        }
        int peek() throws Exception{
            if(size == 0) throw new Exception("Stack is Empty");
            return q.peek();
        }
    }
    public static void main(String[] args) throws Exception {
        StackQueue s = new StackQueue();
        s.push(1);
        s.push(6);
        s.push(9);
        s.push(2);
        System.out.println(s.size);
        System.out.println(s.peek());
        System.out.println(s.pop());
        System.out.println(s.pop());
        System.out.println(s.peek());
        System.out.println(s.size);
    }
}

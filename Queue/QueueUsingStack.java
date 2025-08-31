package Queue;
import java.util.Stack;
public class QueueUsingStack {
    static class QueueStack{
        Stack<Integer> mainStack = new Stack<>();
        Stack<Integer> tempStack = new Stack<>();

        void add(int data){
            if(mainStack.isEmpty()){
                mainStack.push(data);
            }else{
                while(!mainStack.isEmpty()){
                    tempStack.push(mainStack.pop());
                }
                mainStack.push(data);
                while(!tempStack.isEmpty()){
                    mainStack.push(tempStack.pop());
                }
            }
            
        }
        int remove() throws Exception{
            if(mainStack.isEmpty()) throw new Exception("Queue is Empty");

            return mainStack.pop();
        }

        int peek() throws Exception{
            if(mainStack.isEmpty()) throw new Exception("Queue is Empty");
            return mainStack.peek();
        }
    }
    public static void main(String[] args) throws Exception {
        QueueStack q = new QueueStack();
        q.add(4);
        q.add(9);
        q.add(2);
        q.add(5);
        System.out.println(q.peek());
        System.out.println(q.remove());
        System.out.println(q.remove());
        System.out.println(q.peek());
    }
}

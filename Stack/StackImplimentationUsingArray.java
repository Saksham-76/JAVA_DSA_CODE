package Stack;

public class StackImplimentationUsingArray {
    static class Stack{
        private int[] arr = new int[100];
        int ptr = -1;
        public void push(int data){
            if(ptr == arr.length){
                System.out.println("Stack is Full");
                return;
            }
            ptr++;
            arr[ptr] = data;
        }
        // POP
        public int pop(){
            if(ptr == -1){
                System.out.println("Stack is Empty");
                return -1;
            }
            int ans = arr[ptr];
            ptr--;
            return ans;
        }
        //PEEK
        public int peek(){
            if(ptr == -1){
                System.out.println("Stack is Empty");
                return -1;
            }
            return arr[ptr];
        }
        public boolean isEmpty(){
            if(ptr == -1){
                return true;
            }
            return false;
        }
    }
    public static void main(String[] args) {
        
    }
}

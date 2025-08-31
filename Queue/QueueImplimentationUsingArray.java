package Queue;

public class QueueImplimentationUsingArray {
    static class QueueLL{
        private int[] arr = new int[100];
        private int front;
        private int rear = front = -1;
        private int size = 0;
        
        void add(int data) throws Exception{
            if(rear == arr.length) throw new Exception("Queue is Full");
            if(front == -1){
                front++;
            }
            rear++;
            arr[rear] = data;
            size++;
        }
        int remove() throws Exception{
            if(rear == -1) throw new Exception("Queue is Empty");
            int element = arr[front];
            front++;
            if(front > rear){
                front = rear = -1;
                size = 0;
            }
            size--;
            return element;
        }

        int peek() throws Exception{
            if(rear == -1) throw new Exception("Queue is Empty");
            return arr[front];
        }

        
    }
    public static void main(String[] args) throws Exception{
        QueueLL q = new QueueLL();
        q.add(5);
        q.add(7);
        q.add(9);
        q.add(2);
        System.out.println(q.size);
        System.out.println(q.peek());
        System.out.println(q.remove());
        System.out.println(q.remove());
        System.out.println(q.peek());
        System.out.println(q.size);

    }
}

package Queue;

public interface QueueInteface {
    
    void add(int val) ;
    int remove() throws Exception;
    int peek() throws Exception;

}

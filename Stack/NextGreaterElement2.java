package Stack;
import java.util.*;
public class NextGreaterElement2 {
    public static int[] nextGreaterElements(int[] nums) {
        int n = nums.length;
        int ans[] = new int[n];
        Stack<Integer> s = new Stack<>();
        for(int i=n-1; i>=0; i--){
            while(!s.isEmpty() && nums[i] > s.peek()){
                s.pop();
            }
            if(s.isEmpty()){
                ans[i] = -1;
            }else{
                ans[i] = s.peek();
            }
            s.push(nums[i]);
        }
        int last = nums[n-1];
        System.out.println(last);
        for(int i=0; i<n-1; i++){
            System.out.println("Running");
            if(nums[i] > last){
                ans[n-1] = nums[i];
                break;
            }
        }
        return ans;

    }
    public static void main(String[] args) {
        int[] nums = {1,2,3,4,3};
        System.out.println(Arrays.toString(nextGreaterElements(nums)));
    }
}

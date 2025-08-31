package Stack;
import java.util.*;
public class TrappingRainWater {
    public static int[] leftGreater(int[] height){
        int n = height.length;
        int left[] = new int[n];
        Stack<Integer> s = new Stack<>();
        for(int i=0; i<n; i++){
            while(!s.isEmpty() && height[i] >= s.peek()){
                s.pop();
            }
            if(s.isEmpty()){
                left[i] = -1;
                s.push(height[i]);
            }else{
                left[i] = s.peek();
            }

        }
        return left;
    }
    public static int[] rightGreater(int[] height){
        int n = height.length;
        int[] right  = new int[n];
        Stack<Integer> s = new Stack<>();
        for(int i=n-1; i>=0; i--){
            while(!s.isEmpty() && height[i] >= s.peek()){
                s.pop();
            }
            if(s.isEmpty()){
                right[i] = -1;
                s.push(height[i]);
            }else{
                right[i] = s.peek();
            }
        }
        return right;
    }
    public static int trap(int[] height) {
        int n = height.length;
        int[] right  = rightGreater(height);
        int[] left = leftGreater(height);
        int ans = 0;

        for(int i=0; i<n; i++){
            if(right[i] != -1 && left[i] != -1){
                int minHeight = Math.min(right[i], left[i]);
                ans += minHeight-height[i];
            }
        }
        return ans;
        
    }
    public static void main(String[] args) {
        int[] height = {0,1,0,2,1,0,1,3,2,1,2,1};
        // System.out.println(Arrays.toString(rightGreater(height)));
        System.out.println(trap(height));
    }
}

import java.util.*;
public class SingleNumber {
    public static int singleNumberCount(int[] nums){
        if(nums.length == 1){
            return nums[0];
        }
        int n = nums.length;
        int i=0,j=1;
        Arrays.sort(nums);
        while(i < n && j < n){
            if(nums[i] == nums[j]){
                i = i+ 2;
                j = j + 2;
            }else{
                return nums[i];
            }
        }

        return nums[i];
    }
    public static void main(String[] args) {
        int[] nums = {1,0,1,5,2,0,5};

        System.out.println(singleNumberCount(nums));
    }
}

import java.util.Arrays;

public class LargestElementInArray {
    public static int largestElement(int[] nums) {
        Arrays.sort(nums);
        return nums[nums.length-1];
    }
    public static void main(String[] args) {
        int[] nums = {3,3,1,6,2};
        System.out.println(largestElement(nums));
    }
}

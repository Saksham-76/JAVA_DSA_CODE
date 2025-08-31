public class MaximumSubarray {
    public int maxSubArray(int[] nums) {
        int currSum = 0;
        int maxSum = Integer.MIN_VALUE;
        int n = nums.length;
        int j = 0;
        int i=0;
        for(i=0; i<n; i++){
            currSum += nums[i];
            maxSum = Math.max(currSum, maxSum);

            if(currSum <= 0){
                currSum = 0;
                j=i;
            }
        }

        return maxSum;
    }
    public static void main(String[] args) {
        
    }
}

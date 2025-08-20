public class MaxConsecutiveOnes {
    public static int findMaxConsecutiveOnes(int[] nums){
        int i=0, j=0;
        int n = nums.length;
        int ans = 0;
        while(j < n){
            if(nums[j] != 1){
                ans = Math.max(ans, j-i);
                i = j+1;
            }
            j++;
        }

        ans = Math.max(ans, j-i);

        return ans;
    }
    public static void main(String[] args) {
        int[] nums = {1,0,1,1,0,1,0};

        System.out.println(findMaxConsecutiveOnes(nums));
    }
}

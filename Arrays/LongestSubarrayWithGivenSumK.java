public class LongestSubarrayWithGivenSumK {
    public static int countLength(int[] nums, int k){
        int n = nums.length;
        if(n == 1){
            if(nums[0] == k){
                return 1;
            }else{
                return 0;
            }
        }

        int i=0;
        int j=1;
        int currSum = nums[0];
        int ans = 0;

        while(j < n){
            if(currSum == k ){
                if(i == 0){
                    ans = Math.max(ans, ((j-i)));
                }else{
                    ans = Math.max(ans, (j-i));
                }
                currSum += nums[j];
                j++;
            }
            else if(currSum > k){
                currSum -= nums[i];
                i++;
            }else{
                currSum += nums[j];
                j++;
            }
            
        }

        return ans;
    }
    public static void main(String[] args) {
        int[] nums = {10, 3, 4, 1, 1, 2, 8};
        System.out.println(countLength(nums, 10));
    }
}

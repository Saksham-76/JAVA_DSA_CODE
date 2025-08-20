public class SecondLargestElementWithoutSorting {
    public static int largestElement(int[] nums){
        int i = 0;
        int j = nums.length-1;
        int ans = -1;
        while(i <= j){
            if(nums[i] > nums[j]){
                ans = nums[i];
            }else if(nums[i] < nums[j]){
                ans = nums[j];
            }
            i++;
            j--;
        }

        return ans;
    }
    public static void main(String[] args) {
        int nums[] = {10, 10, 10, 10, 10};
        System.out.println(largestElement(nums));
    }
}

public class FindMissingNumberInArray {
    public static int missingNumber(int[] nums){
        int n = nums.length;

        int[] freq = new int[n+1];
        for(int i=0; i<n; i++){
            freq[nums[i]]++;
        }

        for(int i=0; i<n+1; i++){
            if(freq[i] == 0){
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] nums = {9, 6, 4, 2, 3, 5, 7, 0, 1};
        System.out.println(missingNumber(nums));
    }
}

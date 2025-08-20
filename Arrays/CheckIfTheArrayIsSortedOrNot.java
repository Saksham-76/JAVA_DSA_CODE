public class CheckIfTheArrayIsSortedOrNot {
    public static boolean check(int[] nums) {
        if(nums.length == 1){
            return true;
        }
        int n = nums.length;
        int count = 0;

        for(int i=0; i<n; i++){
            if(nums[i] > nums[(i+1) % n]){
                count++;
            }
            if(count > 1){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        
    }
}

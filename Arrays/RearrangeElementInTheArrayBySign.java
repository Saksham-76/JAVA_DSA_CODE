public class RearrangeElementInTheArrayBySign {
    public static int[] rearrangeArray(int[] nums) {
        int i=0;
        int j=0;
        int n = nums.length;
        while(j < n){
            // int curr = nums[j];
            if(i+1 < n && nums[j] < 0){
                i++;
                int temp = nums[j];
                nums[j] = nums[i];
                nums[i] = temp;
                i++;
                j++;
            }else{
                j++;
            }
        }
        return nums;
    }
    public static void main(String[] args) {
        int[] nums = {28,-41,22,-8,-37,46,35,-9,18,-6,19,-26,-37,-10,-9,15,14,31};
        int temp[] = rearrangeArray(nums);
        System.out.println();
    }
}

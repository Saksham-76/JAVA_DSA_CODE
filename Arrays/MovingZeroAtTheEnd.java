import java.util.Arrays;

public class MovingZeroAtTheEnd {
    public static void moveZeroes(int[] nums) {
        int n = nums.length;
        int i=0;
        for(int k=0; k<n; k++){
            if(nums[k] == 0){
                i = k;
                break;
            }
        }

        for(int j=i+1; j<n; j++){
            if(nums[j] != 0){
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                i++;
            }
        }
    }
    public static void main(String[] args) {
        int[] nums= {1};
        moveZeroes(nums);
        System.out.println(Arrays.toString(nums));
    }
}

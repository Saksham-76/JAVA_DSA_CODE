import java.util.Arrays;
import java.util.Collections;

public class SumOFBeautyOfAllSubsubstring{
    public static int beautySum(String s) {
        int arr[] = new int[2];
        int n = s.length();
        int ans = 0;
        for(int i=0; i<n; i++){
            for(int j=i+1; j<n; j++){
                arr = findDiff(arr, s.substring(i,j+1));
                ans += (arr[1] - arr[0]);
            }
        }
        return ans;
    }

    public static int[] findDiff(int[] arr, String s){
        int[] freq = new int[26];
        int n = s.length();
        for(int i=0; i<n; i++){
            freq[s.charAt(i) - 'a']++;
        }

        Arrays.sort(freq);
        arr[1] = freq[25];
        int j=25;
        while(freq[j] != 0){
            arr[0] = freq[j];
            j--;
        }
        return arr;
    }
    public static void main(String[] args) {
        String s = "aabcbaa";
        System.out.println(beautySum(s));
    }
}
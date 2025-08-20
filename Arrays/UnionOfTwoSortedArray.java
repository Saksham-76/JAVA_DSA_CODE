import java.util.HashSet;
import java.util.ArrayList;
public class UnionOfTwoSortedArray {
    public static ArrayList<Integer> findUnion(int[] arr1, int[] arr2, int n, int m){
        HashSet<Integer> set = new HashSet<>();
        ArrayList<Integer> ans = new ArrayList<>();
        set.add(arr1[0]);
        ans.add(arr1[0]);
        for(int i=0; i<n; i++){
            if(!set.contains(arr1[i])){
                set.add(arr1[i]);
                ans.add(arr1[i]);
            }
            
        }

        for(int i=0; i<m; i++){
            if(!set.contains(arr2[i])){
                set.add(arr2[i]);
                ans.add(arr2[i]);
            }
        }
        
        return ans;
    }
    public static void main(String[] args) {
        int[] arr1 = {1,3,5,7,8};
        int[] arr2 = {2,4,5,6,7,9};

        ArrayList<Integer> ans = findUnion(arr1, arr2, arr1.length, arr2.length);
        System.out.println(ans);
    }
}

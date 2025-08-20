public class LargestOddNumberInString {
    public static String largestOddNumber(String num) {
        int n = num.length();
        
        for(int i=n-1; i>=0; i--){
            if((int)num.charAt(i) % 2 == 1) return num.substring(0, i+1);
        }
        return "";
    }
    public static void main(String[] args) {
        String num = "888";
        System.out.println(largestOddNumber(num));
    }
}

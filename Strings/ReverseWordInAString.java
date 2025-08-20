public class ReverseWordInAString {
    public static String reverseWords(String s) {
        StringBuilder sb = new StringBuilder();
        s = s.trim();
        int n = s.length();
        int start = n-1;
        int end = n;

        while(start >= 0){
            if(s.charAt(start) == ' '){
                if(start+1 != end){
                    sb.append(s.substring(start+1, end));
                    sb.append(' ');
                }
                end = start;
            }
            start--;
        }
        sb.append(s.substring(start+1, end));
        

        return sb.toString().trim();
    }
    public static void main(String[] args) {
        String s = "  the    ";
        System.out.println(s);
        System.out.println(reverseWords(s));
    }
}

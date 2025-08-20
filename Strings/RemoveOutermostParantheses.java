public class RemoveOutermostParantheses {
    public static String removeOuterParentheses(String s) {
        int start = 0, end = 0, sum = 0;
        StringBuilder sb = new StringBuilder();
        while(end < s.length()){
            if(s.charAt(end) == '(') sum++;
            else sum--;

            if(sum == 0){
                sb.append(s.substring(start+1, end));
                start = end+1;
            }
            end++;
        }

        return sb.toString();
    }
    public static void main(String[] args) {
        String s = "((())()(()))";
        System.out.println(removeOuterParentheses(s));
    }
}

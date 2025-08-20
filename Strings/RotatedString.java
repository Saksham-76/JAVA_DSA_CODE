public class RotatedString {
    public static boolean rotateString(String s, String goal) {
        if(s.length() != goal.length()) return false;

        String doubled = s + s;

        return doubled.contains(goal);
    
    }
    public static void main(String[] args) {
        String s = "abcde";
        String goal = "creab";
        System.out.println(rotateString(s, goal));
        // StringBuilder sb = new StringBuilder(s);
        // System.out.println(sb);

        // sb.insert(2, 'd');
        // System.out.println(sb);
        // sb.
    }
}

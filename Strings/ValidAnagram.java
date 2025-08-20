import java.util.*;
public class ValidAnagram {
    public static boolean isValid(String s, String t){
        if(s.length() != t.length()) return false;

        char[] ch1 = s.toCharArray();
        char[] ch2 = t.toCharArray();

        Arrays.sort(ch1);
        Arrays.sort(ch2);

        return ch1.equals(ch2);
    }
    public static void main(String[] args) {
        
    }
}

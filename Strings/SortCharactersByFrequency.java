import java.util.*;

public class SortCharactersByFrequency {
    public static void main(String[] args) {
        // PriorityQueue<Character, Integer> pq  = new PriorityQueue<>();
        char n = '5';
        int ch = 'B' - 'A';
        // ch++;
        // System.out.println(++n);
        // char[][] freq = new char[2][3];
        char[][] arr = {{'c','a','b'},{'3','6','2'}};

        for(char[] r: arr){
            Arrays.sort(r);
        }
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[0].length; j++){
                System.out.print(arr[i][j]);
            }
            System.out.println();
        }

        
        

    }
}

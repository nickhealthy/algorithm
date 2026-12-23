import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String word = br.readLine().toUpperCase();
        
        Map<Character, Integer> map = new HashMap();
        for (char ch : word.toCharArray()) {
            map.merge(ch, 1, Integer::sum);
        }
        
        char answer = '?';
        int maxVal = 0;
        for (Map.Entry<Character, Integer> e : map.entrySet()) {
            int currVal = e.getValue();
            if (currVal > maxVal) {
                maxVal = currVal;
                answer = e.getKey();
            } else if (currVal == maxVal) {
                answer = '?';
            }
        }
        
        System.out.println(answer);
    }
}
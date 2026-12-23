import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        
        int charArr[] = new int[26];
        for (char ch: line.toLowerCase().toCharArray()) {
            charArr[((int) ch) - 97]++;
        }
        
        int maxVal = charArr[0];
        for (int n: charArr) {
            maxVal = Math.max(maxVal, n);
        }
        
        char answer = '?';
        int count = 0;
        for (int i = 0; i < 26; i++) {
            if (charArr[i] == maxVal) {
                answer = (char) ('A' + i);
                count++;
            }
        }
        
        System.out.println(count > 1 ? '?' : answer);
    }
}
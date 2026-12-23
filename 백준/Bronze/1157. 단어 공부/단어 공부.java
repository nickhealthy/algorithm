import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        
        int charArr[] = new int[26];
        for (char ch: line.toLowerCase().toCharArray()) {
            charArr[ch - 'a']++;
        }
        
        char answer = '?';
        int maxVal = 0;
        for (int i = 0; i < 26; i++) {
            if (charArr[i] > maxVal) {
                maxVal = charArr[i];
                answer = (char) ('A' + i);
            } else if (charArr[i] == maxVal) {
                answer = '?';
            }
        }
        
        System.out.println(answer);
    }
}
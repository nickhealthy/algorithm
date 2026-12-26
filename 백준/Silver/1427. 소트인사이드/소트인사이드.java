import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        char[] digits = br.readLine().toCharArray();
        
        Arrays.sort(digits);
        
        System.out.println(new StringBuilder(new String(digits)).reverse());
    }
}
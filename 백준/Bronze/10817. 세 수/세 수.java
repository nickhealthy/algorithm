import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int A = Integer.parseInt(st.nextToken());
        int B = Integer.parseInt(st.nextToken());
        int C = Integer.parseInt(st.nextToken());
        
        int answer;
        if (A <= B) {
            if (B <= C) answer = B; // A <= B <= C
            else answer = Math.max(A, C); // C, A <= B 
        } else if (C <= B) {
            answer = B; // C <= B < A
        } else {
            answer = Math.min(A, C); // B < A,C
        }
        
        System.out.println(answer);
    }
}
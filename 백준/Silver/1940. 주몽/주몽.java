import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException {
        final int MAX = 100_000;
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int N = Integer.parseInt(br.readLine());
        int M = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());

        boolean[] seen = new boolean[MAX + 1];
        int count = 0;
        
        for (int i = 0; i < N; i++) {
            int x = Integer.parseInt(st.nextToken());
            int pair = M - x;
            
            if (pair >= 1 && pair <= MAX && seen[pair]) { // 범위 검사 & M 값이 될 짝궁 확인
                count++;
            }
            
            seen[x] = true; // 자기 자신 기록
        }
        
        System.out.println(count);
    }
}
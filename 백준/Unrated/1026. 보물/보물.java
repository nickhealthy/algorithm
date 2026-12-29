import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        Integer[] aNums = new Integer[N];
        for (int i = 0; i < N; i++) {
            aNums[i] = Integer.parseInt(st.nextToken());
        }
        
        st = new StringTokenizer(br.readLine());
        int[] bNums = new int[N];
        for (int i = 0; i < N; i++) {
            bNums[i] = Integer.parseInt(st.nextToken());
        }

        Arrays.sort(aNums, Comparator.reverseOrder());
        Arrays.sort(bNums);
        
        int answer = 0;
        for (int i = 0; i < N; i++) {
            answer += aNums[i] * bNums[i];
        }

        System.out.println(answer);
    }
}
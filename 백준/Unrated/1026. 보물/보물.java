import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());
        
        int[] a = readArray(br, N);
        int[] b = readArray(br, N);

        Arrays.sort(a);
        Arrays.sort(b);
        
        int answer = 0;
        for (int i = 0; i < N; i++) {
            answer += a[i] * b[N - 1 - i];
        }

        System.out.println(answer);
    }
    
    private static int[] readArray(BufferedReader br, int n) throws IOException {
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }
        
        return arr;
    }
}
import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        int[] arr = new int[n];
        int[] count = new int[8001];              // -4000 ~ 4000
        int sum = 0;
        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(br.readLine());
            count[arr[i] + 4000]++;               // 음수 때문에 4000을 더함
            sum += arr[i];
        }

        Arrays.sort(arr);

        // 1. 가장 많이 나온 횟수 구하기
        int maxCount = 0;
        for (int c : count) {
            maxCount = Math.max(maxCount, c);
        }

        // 2. 그 횟수를 가진 값을 작은 것부터 두 개까지만 찾기
        int mode = 0;
        int found = 0;
        for (int i = 0; i < count.length && found < 2; i++) {
            if (count[i] == maxCount) {
                mode = i - 4000;                  // 인덱스를 원래 값으로 되돌림
                found++;
            }
        }

        System.out.println(Math.round((double) sum / n));
        System.out.println(arr[n / 2]);
        System.out.println(mode);
        System.out.println(arr[n - 1] - arr[0]);
    }
}
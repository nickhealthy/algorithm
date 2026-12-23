import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int N = Integer.parseInt(br.readLine());

        Set<String> words = new TreeSet(
            Comparator.comparingInt(String::length)
                .thenComparing(Comparator.naturalOrder())
        );
        for (int i = 0; i < N; i++) {
            words.add(br.readLine());
        }
        
        System.out.println(String.join("\n", words));
    }
}
import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        
        List<Character> list = new ArrayList();
        for (char ch : line.toCharArray()) {
            list.add(ch);
        }
        
        list.sort(Comparator.reverseOrder());
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i));
        }
    }
}
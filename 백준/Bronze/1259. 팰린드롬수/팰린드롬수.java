import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.*;

public class Main {
    /*
     * BOJ 1259. 팰린드롬수
     * -----------------
     * 
     * [문제설몀]
     * 랠림드롬
     * - 뒤어서부터 읽어도 똑같은 단어
     * 
     * 
     * [입력]
	 * 1 <= N <= 99,999
	 * 0 : 입력 종료
	 *
     * [출력]
     * 'yes' or 'no'
     * 
     * [제한사항]
     * 
     */
    public static void main(String[] args) throws IOException {
        // 입력
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringBuilder sb = new StringBuilder();

        // 문제풀이
        
        while(true) {
        	flag = true;
        	N = br.readLine();
        	if(N.equals("0")) {
        		break;
        	}
        	
        	char[] arr = N.toCharArray();
        	
        	for(int i=0;i<arr.length;i++) {
        		if(arr[i] != arr[arr.length-1-i]) {
        			flag = false;
        			break;
        		}
        	}
        	
        	sb.append(flag ? "yes" : "no").append("\n");
        }

        
        // 출력
        bw.write(sb.toString());
        bw.flush();

        bw.close();
        br.close();
    }

    static String N = "";
    static boolean flag;
}

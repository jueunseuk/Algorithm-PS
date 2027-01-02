package Implementation;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main_35554_공학융합프로젝트 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken()) + Integer.parseInt(st.nextToken());

        if(n == 1) {
            System.out.println("SR");
        } else if(n == 2) {
            System.out.println("RA");
        } else {
            System.out.println("AS");
        }
    }
}

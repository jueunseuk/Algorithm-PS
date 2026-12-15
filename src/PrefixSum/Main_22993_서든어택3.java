package PrefixSum;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main_22993_서든어택3 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine(), " ");
        long[] arr = new long[n];
        long me = Long.parseLong(st.nextToken());
        for(int i = 1; i < n; i++) {
            arr[i] = Long.parseLong(st.nextToken());
        }

        Arrays.sort(arr);
        for(int i = 1; i < n; i++) {
            if(arr[i-1] + me > arr[i]) {
                arr[i] += arr[i - 1];
            } else {
                System.out.println("No");
                return;
            }
        }

        System.out.println("Yes");
    }
}

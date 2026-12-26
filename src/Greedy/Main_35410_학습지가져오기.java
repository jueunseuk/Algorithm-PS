package Greedy;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main_35410_학습지가져오기 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());

        StringTokenizer st = new StringTokenizer(br.readLine());
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        Arrays.sort(arr);

        int total = 0;
        int curr = 0;
        for (int i = 0; i < n; i++) {
            if(curr >= arr[i]) {
                total += 1;
                curr += 1;
            } else {
                total += arr[i] - curr + 1;
                curr = arr[i] + 1;
            }
        }

        System.out.println(total);
    }
}

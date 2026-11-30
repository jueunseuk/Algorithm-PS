package Sort;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main_23882_알고리즘수업_선텍정렬2 {

	public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        StringTokenizer st = new StringTokenizer(br.readLine(), " ");
        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());
        
        st = new StringTokenizer(br.readLine());
        int[] arr = new int[n];
        for(int i = 0; i < n; i++) {
        	arr[i] = Integer.parseInt(st.nextToken());
        }
        
        int count = 0;

        for (int last = n - 1; last >= 1; last--) {
            int maxIdx = last;

            for (int i = 0; i < last; i++) {
                if (arr[i] > arr[maxIdx]) {
                    maxIdx = i;
                }
            }

            if (last != maxIdx) {
                int temp = arr[last];
                arr[last] = arr[maxIdx];
                arr[maxIdx] = temp;

                count++;

                if (count == k) {
                    StringBuilder sb = new StringBuilder();

                    for (int num : arr) {
                        sb.append(num).append(" ");
                    }

                    System.out.println(sb.toString().trim());
                    return;
                }
            }
        }

        System.out.println(-1);
    }
}

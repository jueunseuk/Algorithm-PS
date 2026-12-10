package Greedy;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class Main_16630_LeftAndRight {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        char[] dir = br.readLine().toCharArray();

        StringBuilder sb = new StringBuilder();
        List<Integer> right = new ArrayList<>(); // R 뒤에 L이 몇 개 있는지 저장
        int idx = 0;
        while (idx < dir.length) {
            int length = 0;
            while (idx < dir.length && dir[idx++] == 'L') {
                length++;
            }
            right.add(length);
        }
        if(dir[n-2] == 'R') right.add(0);

        int curr = 1;
        for (Integer r : right) {
            if (r == 0) {
                sb.append(curr++).append("\n");
            } else {
                curr += r;
                for (int j = curr; j >= curr - r; j--) {
                    sb.append(j).append("\n");
                }
                curr++;
            }
        }

        System.out.println(sb.toString().trim());
    }
}

package Greedy;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main_35507_GoodBye설탕배달 {
	private static int n;
	private static long[][] arr;

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int T = Integer.parseInt(br.readLine());
		
		StringBuilder sb = new StringBuilder();
		
		StringTokenizer st;
		for(int t = 0; t < T; t++) {
			n = Integer.parseInt(br.readLine());
			initForTC();
			
			for(int i = 0; i < n; i++) {
				st = new StringTokenizer(br.readLine(), " ");
				for(int j = 0; j < 4; j++) {
					arr[i][j] = Long.parseLong(st.nextToken());
				}
			}
			
			boolean flag = true;
			long a = 0, b = 0, c = 0;
			for(int i = 0; i < n; i++) {
				a = Math.max(arr[i][0], a);
				b = Math.max(arr[i][1], b);
				c = Math.max(arr[i][2], c);
				if(a+b+c+i+1 > arr[i][3]) {
					flag = false;
					break;
				}
			}
			
			sb.append(flag ? "YES" : "NO").append("\n");
		}
		
		System.out.println(sb.toString().trim());
	}

	private static void initForTC() {
		arr = new long[n][4];
	}
}

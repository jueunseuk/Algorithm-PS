package Graph.BFS;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main_15591_Mootube {
	private static int n;
	private static List<List<int[]>> list = new ArrayList<>();
	private static boolean[] visit;

	public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        StringTokenizer st = new StringTokenizer(br.readLine(), " ");
        n = Integer.parseInt(st.nextToken());
        int q = Integer.parseInt(st.nextToken());
        
        for(int i = 0; i < n; i++) {
        	list.add(new ArrayList<>());
        }
        
        for(int i = 1; i < n; i++) {
        	st = new StringTokenizer(br.readLine(), " ");
        	int start = Integer.parseInt(st.nextToken())-1;
        	int end = Integer.parseInt(st.nextToken())-1;
        	int v = Integer.parseInt(st.nextToken());
        	list.get(start).add(new int[] {end, v});
        	list.get(end).add(new int[] {start, v});
        }
        
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < q; i++) {
        	st = new StringTokenizer(br.readLine(), " ");
        	int k = Integer.parseInt(st.nextToken());
        	int idx = Integer.parseInt(st.nextToken())-1;
        	
        	sb.append(bfs(k, idx)).append("\n");
        }
        
        System.out.println(sb.toString().trim());
	}

	private static int bfs(int k, int idx) {
		Queue<int[]> q = new ArrayDeque<>();
		visit = new boolean[n];
		
		q.offer(new int[] {idx, Integer.MAX_VALUE});
		visit[idx] = true;
		
		int cnt = 0;
		while(!q.isEmpty()) {
			int[] poll = q.poll();
			
			for(int[] out : list.get(poll[0])) {
				if(visit[out[0]]) continue;
				
				if(out[1] < k) {
					continue;
				}
				
				q.offer(new int[] {out[0], Math.min(out[1], poll[1])});
				visit[out[0]] = true;
				cnt++;
			}
		}
		
		return cnt;
	}

}

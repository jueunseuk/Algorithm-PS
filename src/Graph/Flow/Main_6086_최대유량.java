package Graph.Flow;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main_6086_최대유량 {
	private static int n, m;
	private static List<List<Integer>> list = new ArrayList<>();
	private static int[][] remain;
	private static final int START = 1;
	private static final int END = 2;

	public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine(), " ");
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        
        remain = new int[n+1][n+1];
        
        for(int i = 0; i <= n; i++) {
        	list.add(new ArrayList<>());
        }
        
        for(int i = 0; i < m; i++) {
        	st = new StringTokenizer(br.readLine(), " ");
        	int start = Integer.parseInt(st.nextToken());
        	int end = Integer.parseInt(st.nextToken());
        	
        	remain[start][end]++;
        	list.get(start).add(end);
        	list.get(end).add(start);
        }
        
        System.out.println(maxFlow());
	}

	private static int maxFlow() {
		int result = 0;
		while(bfs()) {
			result++;
		}
		
		return result;
	}
	
	private static boolean bfs() {
		Queue<Integer> q = new ArrayDeque<>();
		int[] parent = new int[n+1];
		
		Arrays.fill(parent, -1);
		
		q.offer(START);
		parent[START] = START;
		
		while(!q.isEmpty()) {
			int poll = q.poll();
			
			for (int next : list.get(poll)) {
	            if (parent[next] != -1 || remain[poll][next] < 1) {
	                continue;
	            }

	            parent[next] = poll;

	            if (next == END) {
	                int v = END;
	                while (v != START) {
	                    int u = parent[v];
	                    remain[u][v]--;
	                    remain[v][u]++;
	                    v = u;
	                }
	                return true;
	            }
	            q.offer(next);
	        }
		}
		
		return false;
	}
}

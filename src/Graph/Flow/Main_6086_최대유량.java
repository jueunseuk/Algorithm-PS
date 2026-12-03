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
	private static int n = 58, m;
	private static List<List<Integer>> list = new ArrayList<>();
	private static int[][] remain;
	private static final int START = 0;
	private static final int END = 25;

	public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        m = Integer.parseInt(br.readLine());
        remain = new int[n][n];
        
        for(int i = 0; i < n; i++) {
        	list.add(new ArrayList<>());
        }
        
        StringTokenizer st;
        for(int i = 0; i < m; i++) {
        	st = new StringTokenizer(br.readLine(), " ");
        	int start = st.nextToken().charAt(0) - 'A';
        	int end = st.nextToken().charAt(0) - 'A';
        	int v = Integer.parseInt(st.nextToken());
        	
        	remain[start][end] += v;
        	remain[end][start] += v;
        	list.get(start).add(end);
        	list.get(end).add(start);
        }
        
        System.out.println(maxFlow());
	}

	private static int maxFlow() {
		int result = 0;
		int v = 0;
		while((v = bfs()) > 0) {
			result += v;
		}
		
		return result;
	}
	
	private static int bfs() {
		Queue<Integer> q = new ArrayDeque<>();
		int[] parent = new int[n];
		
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
	            	int bottleneck = Integer.MAX_VALUE;
	            	
	                int v = END;
	                while (v != START) {
	                	int u = parent[v];
	                	bottleneck = Math.min(remain[u][v], bottleneck);
	                    v = u;
	                }
	                
	                v = END;
	                while (v != START) {
	                	int u = parent[v];
	                	remain[u][v] -= bottleneck;
	                	remain[v][u] += bottleneck;
	                	v = u;
	                }
	                
	                return bottleneck;
	            }
	            
	            q.offer(next);
	        }
		}
		
		return -1;
	}
}

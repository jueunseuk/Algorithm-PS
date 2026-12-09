package Graph.BFS;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main_11451_팩맨 {
	static int row, col;
	static char[][] matrix;
	static boolean[][] visit;
	
	static Queue<Pair> q;
	
	static final int[] dx = {1, -1, 0, 0};
    static final int[] dy = {0, 0, 1, -1};

	public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int T = Integer.parseInt(br.readLine());
        
        StringTokenizer st;
        for(int t = 0; t < T; t++) {
        	st = new StringTokenizer(br.readLine(), " ");
        	row = Integer.parseInt(st.nextToken());
        	col = Integer.parseInt(st.nextToken());
        	
        	init();
        	
        	int[] first = new int[2];
        	for(int i = 0; i < row; i++) {
        		matrix[i] = br.readLine().toCharArray();
        		
        		for(int j = 0; j < col; j++) {
        			if(matrix[i][j] == 'O') {
        				if(first.length > 0) {
        					q.offer(new Pair());
        					
        				} else {
        				}
        			}
        		}
        	}
        	
        	
        }
        
	}

	private static void init() {
		matrix = new char[row][col];
		visit = new boolean[row][col];
		q = new ArrayDeque<>();
	}
	
	static class Pair {
		int x1;
		int y1;
		int x2;
		int y2;
		
	}

}

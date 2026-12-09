package Implementation;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main_14719_빗물 {

	public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        StringTokenizer st = new StringTokenizer(br.readLine(), " ");
        int row = Integer.parseInt(st.nextToken());
        int col = Integer.parseInt(st.nextToken());
        
        boolean[][] matrix = new boolean[row][col];
        st = new StringTokenizer(br.readLine(), " ");
        for(int i = 0; i < col; i++) {
        	int h = Integer.parseInt(st.nextToken());
        	for(int j = row-1; j >= row - h; j--) {
        		matrix[j][i] = true;
        	}
        }
        
        int cnt = 0;
        for(int i = row-1; i >= 0; i--) {
        	int lastWall = -1;
        	for(int j = 0; j < col; j++) {
        		if(matrix[i][j]) {
        			if(lastWall == -1) {
        				lastWall = j;
        			} else {
        				if(matrix[i][j-1]) {
        					lastWall = j;
        					continue;
        				}
        				cnt += j-lastWall-1;
        				lastWall = j;
        			}
        		}
        	}
        }
        
        System.out.println(cnt);
	}
	
	public static void print(boolean[][] matrix) {
		StringBuilder sb = new StringBuilder();
		for(int i = 0; i < matrix.length; i++) {
			for(int j = 0; j < matrix[i].length; j++) {
				sb.append(matrix[i][j] ? "#" : " ");
			}
			sb.append("\n");
		}
		
		System.out.println(sb.toString().trim());
	}
}
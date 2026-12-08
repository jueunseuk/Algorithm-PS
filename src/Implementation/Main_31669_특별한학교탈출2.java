package Implementation;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main_31669_특별한학교탈출2 {

	public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        StringTokenizer st = new StringTokenizer(br.readLine(), " ");
        int row = Integer.parseInt(st.nextToken());
        int col = Integer.parseInt(st.nextToken());
        
        boolean[] or = new boolean[col];
        for(int i = 0; i < row; i++) {
        	String input = br.readLine();
        	for(int j = 0; j < col; j++) {
        		or[j] = or[j] || input.charAt(j) == 'O';
        	}
        }
        
        for(int i = 0; i < col; i++) {
        	if(!or[i]) {
        		System.out.println(i+1);
        		return;
        	}
        }
        
        System.out.println("ESCAPE FAILED");
	}
}
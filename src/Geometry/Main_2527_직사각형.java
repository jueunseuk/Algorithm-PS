package Geometry;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main_2527_직사각형 {

	public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int sx1, sy1, ex1, ey1, sx2, sy2, ex2, ey2;
        
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();
        for(int t = 0; t < 4; t++) {
        	st = new StringTokenizer(br.readLine(), " ");
        	sx1 = Integer.parseInt(st.nextToken());
        	sy1 = Integer.parseInt(st.nextToken());
        	ex1 = Integer.parseInt(st.nextToken());
        	ey1 = Integer.parseInt(st.nextToken());
        	sx2 = Integer.parseInt(st.nextToken());
        	sy2 = Integer.parseInt(st.nextToken());
        	ex2 = Integer.parseInt(st.nextToken());
        	ey2 = Integer.parseInt(st.nextToken());
        	
        	int left = Math.max(sx1, sx2);
        	int right = Math.min(ex1, ex2);

        	int bottom = Math.max(sy1, sy2);
        	int top = Math.min(ey1, ey2);
        	
        	int width = right - left;
        	int height = top - bottom;
        	
        	if (width < 0 || height < 0) {
        	    sb.append("d");
        	} else if (width == 0 && height == 0) {
        	    sb.append("c");
        	} else if (width == 0 || height == 0) {
        	    sb.append("b");
        	} else {
        	    sb.append("a");
        	}
        	
        	sb.append("\n");
        }
        
        System.out.println(sb.toString().trim());
	}
}

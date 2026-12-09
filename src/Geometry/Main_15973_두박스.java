package Geometry;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main_15973_두박스 {

	public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        long sx1, sy1, ex1, ey1, sx2, sy2, ex2, ey2;
        
        StringTokenizer st = new StringTokenizer(br.readLine(), " ");
    	sx1 = Integer.parseInt(st.nextToken());
    	sy1 = Integer.parseInt(st.nextToken());
    	ex1 = Integer.parseInt(st.nextToken());
    	ey1 = Integer.parseInt(st.nextToken());
    	
    	st = new StringTokenizer(br.readLine(), " ");
    	sx2 = Integer.parseInt(st.nextToken());
    	sy2 = Integer.parseInt(st.nextToken());
    	ex2 = Integer.parseInt(st.nextToken());
    	ey2 = Integer.parseInt(st.nextToken());
    	
    	long left = Math.max(sx1, sx2);
    	long right = Math.min(ex1, ex2);

    	long bottom = Math.max(sy1, sy2);
    	long top = Math.min(ey1, ey2);
    	
    	long width = right - left;
    	long height = top - bottom;
    	
    	StringBuilder sb = new StringBuilder();
    	if (width < 0 || height < 0) {
    	    sb.append("NULL");
    	} else if (width == 0 && height == 0) {
    	    sb.append("POINT");
    	} else if (width == 0 || height == 0) {
    	    sb.append("LINE");
    	} else {
    	    sb.append("FACE");
    	}
        
        System.out.println(sb.toString().trim());
	}
}

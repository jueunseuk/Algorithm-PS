package DataStructure;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Stack;
import java.util.StringTokenizer;

public class Main_23300_웹브라우저2 {
	private static Stack<Integer> back = new Stack<>();
	private static Stack<Integer> front = new Stack<>();
	private static int curr = -1;
	
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		StringTokenizer st = new StringTokenizer(br.readLine());
		int n = Integer.parseInt(st.nextToken());
		int query = Integer.parseInt(st.nextToken());
		
		for(int i = 0; i < query; i++) {
		    st = new StringTokenizer(br.readLine(), " ");
		    char op = st.nextToken().charAt(0);
		    int v = -1;
		    if(op == 'A') {
		        v = Integer.parseInt(st.nextToken());
		    }
		    
		    handler(op, v);
		}
		
		StringBuilder sb = new StringBuilder();
		sb.append(curr).append("\n");
		
		if(!back.isEmpty()) {
			while(!back.isEmpty()) {
				sb.append(back.pop()).append(" ");
			}
			sb.deleteCharAt(sb.length()-1);
			sb.append("\n");
		} else {
			sb.append(-1).append("\n");
		}
		
		if(!front.isEmpty()) {
			while(!front.isEmpty()) {
				sb.append(front.pop()).append(" ");
			}
			sb.deleteCharAt(sb.length()-1);
			sb.append("\n");
		} else {
			sb.append(-1).append("\n");
		}
		
		System.out.println(sb.toString().trim());
	}
	
	private static void handler(char op, int v) {
	    switch(op) {
	        case 'B': {
	            backward();
	            break;
	        }
	        case 'F': {
	            forward();
	            break;
	        }
	        case 'A': {
	            access(v);
	            break;
	        }
	        case 'C': {
	            compress();
	            break;
	        }
	    }
	}
	
	private static void backward() {
	    if(back.isEmpty()) {
	        return;
	    }
	    
	    front.push(curr);
	    curr = back.pop();
	}
	
	private static void forward() {
	    if(front.isEmpty()) {
	        return;
	    }
	    
	    back.push(curr);
	    curr = front.pop();
	}
	
	private static void access(int page) {
	    if(curr != -1) {
	        back.push(curr);
	    }
	    
	    front.clear();
	    curr = page;
	}
	
	private static void compress() {
	    if(back.isEmpty()) {
	        return;
	    }
	    
	    int idx = 0;

	    for(int i = 1; i < back.size(); i++) {
	        if(!back.get(idx).equals(back.get(i))) {
	            back.set(++idx, back.get(i));
	        }
	    }

	    back.setSize(idx + 1);
	}
}
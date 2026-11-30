package StringAlgorithm;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

public class Main_9612_MaximumWordFrequency {

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int n = Integer.parseInt(br.readLine());
		
		Map<String, Integer> map = new HashMap<>();
		
		for(int i = 0; i < n; i++) {
			String str = br.readLine();
			map.put(str, map.getOrDefault(str, 0)+1);
		}
		
		int max = 0;
		String str = null;
		for(Map.Entry<String, Integer> m : map.entrySet()) {
			if(str == null) {
				max = m.getValue();
				str = m.getKey();
				continue;
			}
			
			if(m.getValue() >= max && m.getKey().compareTo(str) > 0) {
				max = m.getValue();
				str = m.getKey();
			}
		}
		
		System.out.println(str+" "+max);
	}
}
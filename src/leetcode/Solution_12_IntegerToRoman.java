package leetcode;

public class Solution_12_IntegerToRoman {
	
	public static void main(String[] args) {
		
	}
	
	static StringBuilder sb = new StringBuilder();

	public static String intToRoman(int num) {
		int pow = 1;
		while(num != 0) {
			sb.insert(0, getRoman(num % 10, pow));
			num /= 10;
			pow++;
		}
		
        return sb.toString();
    }
	
	private static String getRoman(int digit, int pow) {
		switch(pow) {
			case 1 : {
				switch(digit) {
					case 0: {
						return "";
					}
					case 1: {
						return "I";
					}
					case 2: {
						return "II";
					}
					case 3: {
						return "III";
					}
					case 4: {
						return "IV";
					}
					case 5: {
						return "V";
					}
					case 6: {
						return "VI";
					}
					case 7: {
						return "VII";
					}
					case 8: {
						return "VIII";
					}
					case 9: {
						return "IX";
					}
				}
				break;
			}
			case 2 : {
				switch(digit) {
					case 0: {
						return "";
					}
					case 1: {
						return "I";
					}
					case 2: {
						return "II";
					}
					case 3: {
						return "III";
					}
					case 4: {
						return "IV";
					}
					case 5: {
						return "V";
					}
					case 6: {
						return "VI";
					}
					case 7: {
						return "VII";
					}
					case 8: {
						return "VIII";
					}
					case 9: {
						return "IX";
					}
				}
				break;
			}
			case 3 : {
				switch(digit) {
					case 0: {
						return "";
					}
					case 1: {
						return "I";
					}
					case 2: {
						return "II";
					}
					case 3: {
						return "III";
					}
					case 4: {
						return "IV";
					}
					case 5: {
						return "V";
					}
					case 6: {
						return "VI";
					}
					case 7: {
						return "VII";
					}
					case 8: {
						return "VIII";
					}
					case 9: {
						return "IX";
					}
				}
				break;
			}
			case 4 : {
				switch(digit) {
					case 0: {
						return "";
					}
					case 1: {
						return "I";
					}
					case 2: {
						return "II";
					}
					case 3: {
						return "III";
					}
					case 4: {
						return "IV";
					}
					case 5: {
						return "V";
					}
					case 6: {
						return "VI";
					}
					case 7: {
						return "VII";
					}
					case 8: {
						return "VIII";
					}
					case 9: {
						return "IX";
					}
				}
				break;
			}
		}
		
		return "";
	}
}
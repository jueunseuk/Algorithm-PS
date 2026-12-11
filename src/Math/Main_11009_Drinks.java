package Math;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.StringTokenizer;

public class Main_11009_Drinks {
    private static final BigInteger[] fact = new BigInteger[61];

    public static void main(String[] args) throws IOException {
        fact[0] = BigInteger.ONE;
        for (int i = 1; i <= 60; i++) {
            fact[i] = fact[i - 1].multiply(BigInteger.valueOf(i));
        }

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int T = Integer.parseInt(br.readLine());

        StringTokenizer st;
        StringBuilder sb = new StringBuilder();
        for(int t = 0; t < T; t++) {
            st = new StringTokenizer(br.readLine(), " ");
            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());

            BigInteger total = fact[n + m];

            BigInteger win = BigInteger.ZERO;
            BigInteger redCount = BigInteger.valueOf(n);

            for (int p = 1; p - 1 <= m; p += 2) {
                int whiteUsed = p - 1;
                BigInteger permWhite = fact[m].divide(fact[m - whiteUsed]);
                BigInteger waysAtP = permWhite.multiply(redCount).multiply(fact[n + m - p]);
                win = win.add(waysAtP);
            }

            BigInteger gcd = win.gcd(total);
            long numerator = win.divide(gcd).longValue();
            long denominator = total.divide(gcd).longValue();

            sb.append(numerator).append("/").append(denominator).append("\n");
        }

        System.out.print(sb.toString().trim());
    }
}
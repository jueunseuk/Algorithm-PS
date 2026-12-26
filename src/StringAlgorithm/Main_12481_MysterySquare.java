package StringAlgorithm;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main_12481_MysterySquare {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int T = Integer.parseInt(br.readLine());

        Binary[] binaries = new Binary[61];
        for(int i = 1; i <= 30; i++) {
            String binary = Integer.toBinaryString(i);
            System.out.println(binary);
        }
    }

    static class Binary {
        long num;
        String origin;
        int length;


    }
}

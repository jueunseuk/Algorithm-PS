package Implementation;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.math.BigInteger;

public class Main_16891_탄성충돌 {

    static class Frac {
        BigInteger num;
        BigInteger den;

        Frac(long n, long d) {
            this(BigInteger.valueOf(n), BigInteger.valueOf(d));
        }

        Frac(BigInteger n, BigInteger d) {
            if (d.signum() < 0) {
                n = n.negate();
                d = d.negate();
            }
            BigInteger g = n.gcd(d);
            this.num = n.divide(g);
            this.den = d.divide(g);
        }

        Frac add(Frac o) {
            return new Frac(
                this.num.multiply(o.den).add(o.num.multiply(this.den)),
                this.den.multiply(o.den)
            );
        }

        Frac sub(Frac o) {
            return new Frac(
                this.num.multiply(o.den).subtract(o.num.multiply(this.den)),
                this.den.multiply(o.den)
            );
        }

        Frac mul(Frac o) {
            return new Frac(this.num.multiply(o.num), this.den.multiply(o.den));
        }

        Frac negate() {
            return new Frac(this.num.negate(), this.den);
        }

        int signum() {
            return this.num.signum();
        }

        int compareTo(Frac o) {
            return this.num.multiply(o.den).compareTo(o.num.multiply(this.den));
        }
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());

        Frac mA = new Frac(1, 1);
        Frac mB = new Frac((long) n * n, 1);

        Frac vA = new Frac(0, 1);
        Frac vB = new Frac(-1, 1);

        Frac sumM = mA.add(mB);
        Frac diffM = mA.sub(mB);
        Frac two = new Frac(2, 1);

        Frac c1 = diffM.mul(new Frac(BigInteger.ONE, sumM.num));
        Frac kAA = new Frac(mA.num.subtract(mB.num), mA.num.add(mB.num));
        Frac kAB = new Frac(mB.num.multiply(BigInteger.TWO), mA.num.add(mB.num));
        Frac kBA = new Frac(mA.num.multiply(BigInteger.TWO), mA.num.add(mB.num));
        Frac kBB = new Frac(mB.num.subtract(mA.num), mA.num.add(mB.num));

        long count = 0;

        while (vA.compareTo(vB) > 0 || vA.signum() < 0) {
            if (vA.compareTo(vB) > 0) {
                Frac nextVA = kAA.mul(vA).add(kAB.mul(vB));
                Frac nextVB = kBA.mul(vA).add(kBB.mul(vB));
                vA = nextVA;
                vB = nextVB;
                count++;
            }

            if (vA.signum() < 0) {
                vA = vA.negate();
                count++;
            }
        }

        System.out.println(count);
    }
}
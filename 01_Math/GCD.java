// Q. 11

class GCD {
    public int gcd(int n1, int n2) {
        while (n2 != 0) {
            int remainder = n1 % n2;
            n1 = n2;
            n2 = remainder;
        }

        return n1;
    }
}
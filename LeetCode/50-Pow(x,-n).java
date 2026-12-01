class Solution {
    private double binExponent(double base, int power) {
        if (power == 0)
            return 1;

        if (base == 0)
            return 0;

        if (power % 2 == 0)
            return binExponent(base * base, power / 2);

        // 2**7 = 2 * 2**6 = 2 * ((2**2)**3
        return base * binExponent(base * base, power / 2);
    }

    public double myPow(double x, int n) {
        // 3**8 = (3**2)**4 = ((3**2)**2)**2 -> O(log2(n))
        // x**(-n) = 1 / x**n
        if (n < 0) {
            return 1.0 / binExponent(x, n);
        } else {
            return binExponent(x, n);
        }
    }
}
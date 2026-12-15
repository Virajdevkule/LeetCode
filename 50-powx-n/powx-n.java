class Solution {
    public double myPow(double x, int n) {

        long binform = n;

        boolean negative = false;

        if (binform < 0) {
            negative = true;
            binform = -binform;
        }

        double ans = 1.0;

        while (binform > 0) {

            if (binform % 2 == 1) {
                ans *= x;
            }

            x *= x;
            binform /= 2;
        }

        if (negative) {
            return 1.0 / ans;
        }

        return ans;
    }
}
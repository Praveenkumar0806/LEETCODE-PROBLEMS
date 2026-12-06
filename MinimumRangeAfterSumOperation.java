class MinimumRangeAfterSumOperation{
    public int minRange(int a, int b, int c) {
        int ans = Math.abs(Math.max(a, Math.max(b, c))
                         - Math.min(a, Math.min(b, c)));

        int n1 = b + c;
        ans = Math.min(ans, Math.abs(
            Math.max(n1, Math.max(b, c)) -
            Math.min(n1, Math.min(b, c))
        ));

        int n2 = a + c;
        ans = Math.min(ans, Math.abs(
            Math.max(a, Math.max(n2, c)) -
            Math.min(a, Math.min(n2, c))
        ));

        int n3 = a + b;
        ans = Math.min(ans, Math.abs(
            Math.max(a, Math.max(b, n3)) -
            Math.min(a, Math.min(b, n3))
        ));

        return ans;
    }
}
        
       
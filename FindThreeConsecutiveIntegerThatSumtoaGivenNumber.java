class FindThreeConsecutiveIntegerThatSumtoaGivenNumber{
    public long[] sumOfThree(long n) {
        long[] res=new long[3];
        if (n % 3 != 0) {
            return new long[0];
        }

        long mid = n / 3;

        res[0] = mid - 1;
        res[1] = mid;
        res[2] = mid + 1;

        return res;
       // return lon;
    }
}
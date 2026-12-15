class  ValidateStackSequences{
    public boolean validateStackSequences(int[] a, int[] b) {
        Stack<Integer> s = new Stack<>();
        int i = 0;
        int j = 0;

        while (i < a.length) {
            s.push(a[i]);

            while (!s.isEmpty() && j < b.length && s.peek() == b[j]) {
                s.pop();
                j++;
            }

            i++;
        }

        return j == b.length?true:false;
    }
}
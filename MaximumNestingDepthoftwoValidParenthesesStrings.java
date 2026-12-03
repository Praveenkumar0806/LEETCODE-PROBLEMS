class MaximumNestingDepthoftwoValidParenthesesStrings{
    public int[] maxDepthAfterSplit(String s) {
        int val = 0;
int[] a=new int[s.length()];
        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) == '(') {
                val++;
            } 
            else {
                if (val % 2 == 0) {
                    a[i] = 1;
                } 
                else {
                    a[i] = 0;
                }

                val--;
                continue;
            }

            if (val % 2 == 0) {
                a[i] = 1;
            } 
            else {
                a[i] = 0;
            }
        }
        return a;
    }
}
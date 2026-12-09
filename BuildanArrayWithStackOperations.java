class BuildanArrayWithStackOperations{
    public List<String> buildArray(int[] a, int n) {
        List<String> stack = new ArrayList<>();

    String s1 = "Push";
    String s2 = "Pop";
    int x = 0;
    for (int i = 1; i <= n; i++) {
        if (x < a.length && i == a[x]) {
            stack.add(s1);
            x++;
        }
        else {
            stack.add(s1);
            stack.add(s2);
        }
        if (x == a.length) {
            break;
        }
    }
    return stack;
    }
}
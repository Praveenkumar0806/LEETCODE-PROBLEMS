class CountMonobitIntegers{
    public int countMonobit(int n) {
        int count = 1;

        for(int i = 1; i <= n; i++) {
            int tmp = i;
            String s = "";

            while(tmp != 0) {
                int digit = tmp % 2;
                s += digit;
                tmp = tmp / 2;
            }

            boolean found = true;

            for(int j = 1; j < s.length(); j++) {
                if(s.charAt(j) != s.charAt(0)) {
                    found = false;
                    break;
                }
            }

            if(found) {
                count++;
            }
        }

        return count;
    }
}
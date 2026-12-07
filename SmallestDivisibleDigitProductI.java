class SmallestDivisibleDigitProductI{
    public int smallestNumber(int n, int t) {
        boolean found=true;
        int ans=0;
        while(found){
            int num=n;
            int tmp=num;
            int sum=1;
            while(num!=0){
                int digit=num%10;
                sum*=digit;
                num=num/10;
            }
            if(sum%t==0){
                ans=tmp;
                found=false;
            }
            else{
                n++;
            }
        }
        return ans;
    }
}
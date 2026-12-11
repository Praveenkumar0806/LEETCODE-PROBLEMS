class MaximumNumberofPairsinArray{
    public int[] numberOfPairs(int[] a) {
        //  int[] b=new int[10];
        // int x=0;
        // int y=0;
        // for(int i=0;i<nums.length;i++)
        // {
           
        //    b[nums[i]]=1;
          
        //      if(b[nums[i]]==1)
        //     {
        //         b[nums[i]]=0;
                
        //         y++;
        //     }
        //     else{
        //         b[nums[i]]=1;
        //     }
            
        // }
        //       x = 0;
        // for(int i = 0; i < b.length; i++)
        // {
        //     x += b[i];  // remaining 1's are leftover
        // }
        
        // int[] c=new int[2];
        // c[0]=y;
        // c[1]=x;
        // return c;
       Arrays.sort(a);

        int i = 0;
        int j = i + 1;

        int count1 = 0;
        int count2 = 0;

        while (i < a.length) {

            if (j < a.length && a[i] == a[j]) {

                i += 2;
                j = i + 1;
                count1++;

            } else {

                count2++;
                i++;
                j = i + 1;

            }
        }

        int[] res = new int[2];

        res[0] = count1;
        res[1] = count2;
        return res;
    }
}
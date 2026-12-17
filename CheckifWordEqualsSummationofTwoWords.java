class CheckifWordEqualsSummationofTwoWords{
    public boolean isSumEqual(String s1, String s2, String s3) {
        int val1=0;
        int val2=0;
        int val3=0;
        for(int i=0;i<s1.length();i++){
           val1 = val1 * 10 + (s1.charAt(i) - 'a');
        }
        for(int i=0;i<s2.length();i++){
            val2= val2 * 10 + (s2.charAt(i) - 'a');
        }
        
        for(int i=0;i<s3.length();i++){
val3 = val3 * 10 + (s3.charAt(i) - 'a');  
      }
        return val3==val1+val2;
    }
}
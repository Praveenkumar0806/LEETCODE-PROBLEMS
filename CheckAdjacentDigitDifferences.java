class CheckAdjacentDigitDifferences{
    public boolean isAdjacentDiffAtMostTwo(String s) {
        boolean found=true;
      for(int i=0;i<s.length()-1;i++){
        int n1=s.charAt(i)-'0';
        int n2=s.charAt(i+1)-'0';
        if(Math.abs(n1-n2)<=2){
            continue;
        }
        else{
            found=false;
        }
      }
      return found;
    }
}
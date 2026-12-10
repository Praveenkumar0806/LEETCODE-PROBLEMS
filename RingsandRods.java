class RingsandRods{
    public int countPoints(String s) {
        int max=Integer.MIN_VALUE;
		for(int i=0; i<s.length(); i++) {
			if(Character.isDigit(s.charAt(i))) {
				max=Math.max(max,s.charAt(i)-'0');
			}
		}
		System.out.println(max);
		String tmp1="B";
		String tmp2="G";
		String tmp3="R";
		int count=0;
		for(int i=0; i<=max; i++) {
			String val1= tmp1;
			String val2   =tmp2;
			String val3 =tmp3;
			val1+=i;
			val2+=i;
			val3+=i;

			if(s.contains(val1) && s.contains(val2) && s.contains(val3)) {
				count++;
			}
		
		}
        return count;
    }
}
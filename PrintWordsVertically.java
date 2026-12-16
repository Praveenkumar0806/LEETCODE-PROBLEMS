class PrintWordsVertically{
    public List<String> printVertically(String s) {
        	String[] s1=s.split(" ");
		//System.out.println(Arrays.toString(s1));
		List<String>l=new ArrayList<>();
		int x=0;
		int check=0;

		for (int i = 0; i < s1.length; i++) {
			check = Math.max(check, s1[i].length());
		}

		while (x < check) {
			String tmp = "";

			for (int i = 0; i < s1.length; i++) {

				if (s1[i].length() <= x) {
					tmp += " ";
				} else {
					tmp += s1[i].charAt(x);
				}
			} x++;
            l.add(tmp.stripTrailing());
        }
return l;
    }
}
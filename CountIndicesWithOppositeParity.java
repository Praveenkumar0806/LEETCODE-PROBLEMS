class CountIndicesWithOppositeParity{
    public int[] countOppositeParity(int[] a) {
        int[] res=new int[a.length];
		for(int i=0;i<a.length;i++){
		    int diff=0;
		    boolean found = a[i]%2==0 ? true : false;
		    for(int j=i+1;j<a.length;j++){
		        if ((found && a[j] % 2 != 0) ||
                    (!found && a[j] % 2 == 0)){
		            diff++;
		        }
		    }
		    res[i]=diff;
		}
return res;
    }
}
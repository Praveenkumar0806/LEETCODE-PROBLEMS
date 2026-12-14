class  ValidWord{
    public boolean isValid(String s) {
       char[] ch = s.toCharArray();

        int vov = 0;
        int cha = 0;
        int noncha = 0;

        if(s.length() < 3) {
            return false;
        }

        for(int i = 0; i < ch.length; i++) {

            if(ch[i] == 'a' || ch[i] == 'e' || ch[i] == 'i' ||
               ch[i] == 'o' || ch[i] == 'u' ||
               ch[i] == 'A' || ch[i] == 'E' || ch[i] == 'I' ||
               ch[i] == 'O' || ch[i] == 'U') {

                vov++;
            }
            else if(!Character.isLetterOrDigit(ch[i])) {
    return false;
}
            else if(Character.isDigit(ch[i])) {
                cha++;
            }
            else if(Character.isLetter(ch[i])) {
                noncha++;
            }
        }

        if(vov >= 1 && noncha >= 1) {
            return true;
        }

        return false;}
}
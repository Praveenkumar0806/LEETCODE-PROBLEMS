
class ReplaceWords{
    public String replaceWords(List<String> dictionary, String sentence) {

        String[] s1 = sentence.split(" ");

        for (int i = 0; i < s1.length; i++) {

            String tmp1 = s1[i];

            for (int j = 0; j < dictionary.size(); j++) {

                String tmp2 = dictionary.get(j);

                if (s1[i].startsWith(tmp2)) {

                    if (tmp1.length() > tmp2.length()) {
                        tmp1 = tmp2;
                    }
                }
            }

            s1[i] = tmp1;
        }

        String res = "";

        for (int i = 0; i < s1.length; i++) {
            res += s1[i];

            if (i < s1.length - 1) {
                res += " ";
            }
        }

        return res;
    }
}

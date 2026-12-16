class Solution {
    public String longestCommonPrefix(String[] strs) {

        if (strs.length == 0)
            return "";

        int c = 1;

        while (c <= strs[0].length()) {

            boolean match = true;

            for (int i = 1; i < strs.length; i++) {

                if (c > strs[i].length() ||
                    !strs[0].substring(0, c).equals(strs[i].substring(0, c))) {

                    match = false;
                    break;
                }
            }

            if (match == false) {
                return strs[0].substring(0, c - 1);
            }

            c++;
        }

        return strs[0];
    }
}
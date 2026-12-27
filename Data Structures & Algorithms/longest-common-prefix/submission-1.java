class Solution {
    public String longestCommonPrefix(String[] strs) {
        // Take the first word and loop through it comparing each letter 
        // Stops when first word is over or when a word in the middle ends/different
        String longestString = "";
        // return word if only 1 word
        if(strs.length == 1) {
            return strs[0];
        }
        for(int i = 0; i < strs[0].length(); i++){
            for(int j = 1; j < strs.length; j++) {

                if(i >= strs[j].length()) {
                    return longestString;
                }

                if(!strs[0].substring(i, i + 1).equals(strs[j].substring(i, i + 1))) { // inequality check
                    return longestString;
                }
            }

            longestString = longestString + strs[0].substring(i, i + 1);
        }

        return longestString;
    }
}
class Solution {
    public boolean isAnagram(String s, String t) {

        if(s.length() != t.length()) {
            return false;
        }


        Map<String, Integer> countS = new HashMap<>();
        Map<String, Integer> countT = new HashMap<>();

        for(int i = 0; i < s.length(); i++) {
            if (countS.containsKey(s.substring(i, i + 1))) {
                int value = countS.get(s.substring(i, i + 1));
                countS.put(s.substring(i, i + 1), value + 1);
            } else {
                countS.put(s.substring(i, i + 1), 1);
            }
        }

        for(int i = 0; i < t.length(); i++) {
            if (countT.containsKey(t.substring(i, i + 1))) {
                int value = countT.get(t.substring(i, i + 1));
                countT.put(t.substring(i, i + 1), value + 1);
            } else {
                countT.put(t.substring(i , i + 1), 1);
            }
        }


        return countS.equals(countT);


    }
}

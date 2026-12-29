class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> ans = new ArrayList<>();

        HashMap<String, List<String>> map = new HashMap<>();

        for(int i = 0; i < strs.length; i++) {
            char [] letters = strs[i].toCharArray();
            Arrays.sort(letters);
            String key = new String(letters);

            if(map.containsKey(key)) {
                List<String> temp = map.get(key);
                temp.add(strs[i]);
                map.put(key, temp);
            } else {
                List <String> temp = new ArrayList<>();
                temp.add(strs[i]);
                map.put(key, temp);
            }
        }

        for(List<String> temp: map.values()) {
            ans.add(temp);
        }

        return ans; 
    }
}

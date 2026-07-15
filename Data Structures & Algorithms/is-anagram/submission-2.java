class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character, Integer> string1 = new HashMap<>();
        for(char c: s.toCharArray()){
            int count = string1.getOrDefault(c, 0);
            string1.put(c, count + 1);
        }
        HashMap<Character, Integer> string2 = new HashMap<>();
        for(char c: t.toCharArray()){
            int count = string2.getOrDefault(c, 0);
            string2.put(c, count + 1);
        }
        int count = 0;
        for(Character key: string1.keySet()){
            if(string2.containsKey(key)){
                if(string1.get(key) - string2.get(key) == 0){
                    count++;
                }
            }
        }   
        if(string1.size() == count && string2.size()==count){
            return true;
        } else {
            return false;
        }

    }
}

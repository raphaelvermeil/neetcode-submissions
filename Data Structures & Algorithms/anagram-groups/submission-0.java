class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> res = new ArrayList<>();
        List<String> strs1 = new ArrayList<>();
        for(String s: strs){
            strs1.add(s);
        }
        while (strs1.size() > 0){
            HashMap<Character, Integer> string1 = new HashMap<>();
            List<String> currentSubList = new ArrayList<>();
            currentSubList.add(strs1.get(0));
            for(char c: strs1.get(0).toCharArray()){
                int count = string1.getOrDefault(c, 0);
                string1.put(c, count + 1);
            }

            for(int i = 1; i <= strs1.size()-1; i++){
                HashMap<Character, Integer> string2 = new HashMap<>();
                for(char c: strs1.get(i).toCharArray()){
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
                    currentSubList.add(strs1.get(i));


                } else {
                    continue;
                }
            }
            for(String y: currentSubList){
                int index = strs1.indexOf(y);
                if(index != -1){
                    strs1.remove(index);
                }
            }

            res.add(currentSubList);
        }
        return res;
    }
}

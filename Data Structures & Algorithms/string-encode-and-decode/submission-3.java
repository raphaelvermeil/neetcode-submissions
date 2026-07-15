class Solution {

    public String encode(List<String> strs) {
        String str = "";
        for(int i = 0; i < strs.size(); i++) {
            str = str + String.valueOf(strs.get(i).length()) + "#" + strs.get(i);
        }
        System.out.println(str);
        return str;
    }

    public List<String> decode(String str) {   
        
        List<String> strs = new ArrayList<String>();

        StringBuilder sb = new StringBuilder(str);

        while(sb.length() > 0){
        int pointer1 = sb.indexOf("#");
        String numberString = sb.substring(0, pointer1);
        int number = Integer.parseInt(numberString);
        int pointer2 = pointer1 + 1;
        int pointer3 = pointer2 + number;
        String word = sb.substring(pointer2, pointer3);
        strs.add(word);
        sb.delete(0, pointer3);
        }

        

        return strs;
    }
}

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> charCount = new HashMap<Integer, Integer>();

        //Storing char count into hashmap
        for(int c: nums) {
            if(charCount.containsKey(c)){
                int value = charCount.get(c);
                value++;
                charCount.replace(c, value);
            } else {
                charCount.put(c, 1);
            }
        }

        //int[][] buckets = new int[nums.length][nums.length];

        //Creating ArrayList of ArrayLists of Integers
        ArrayList<ArrayList<Integer>> buckets = new ArrayList<ArrayList<Integer>>();

        //Initialise
        for(int i = 0; i <= nums.length; i++){
            ArrayList<Integer> list = new ArrayList<Integer>();
            buckets.add(list);
        }


        //For each key, store key in sub arrayList which index corresponds to the value of said key
        for (Integer key: charCount.keySet()) {
            Integer value = charCount.get(key);
            buckets.get(value).add(key);
            
        }

        //List that is going to contain top k, used to check if complete
        ArrayList<Integer> klist = new ArrayList<Integer>();

        //check every bucket, starting from biggest index bucket, stopping when we have our top k in klist
        for(int i = (buckets.size() - 1); i >= 0; i--){
            for(int j = 0; j < buckets.get(i).size(); j++){
                klist.add(buckets.get(i).get(j));
                if(klist.size() == k){
                    //convert Arraylist<Integer> into int[]
                    int[] intArray = klist.stream().mapToInt(Integer::intValue).toArray(); 
                    return intArray;
                }
            }
        }
        return klist.stream().mapToInt(Integer::intValue).toArray(); 
    }
}

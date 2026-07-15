class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> dup = new HashSet<>();
        for(int c: nums){
            if(dup.add(Integer.valueOf(c))){
                
            } else {
                return true;
            }
        } 
        return false;
    }
}
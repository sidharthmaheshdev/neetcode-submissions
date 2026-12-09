class Solution {
    public boolean hasDuplicate(int[] nums) {

        HashMap<Integer,Integer> memory = new HashMap<>();

        for(int num : nums){
            if(!memory.containsKey(num)){
                memory.put(num, num);
            }else{
                return true;
            }
        }
        return false;
    }
}
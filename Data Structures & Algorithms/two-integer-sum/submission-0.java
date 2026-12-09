class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> memory = new HashMap<>();

        for(int i = 0 ; i< nums.length; i++){

            int remainder = target-nums[i];

            if(!memory.containsKey(remainder)){
                memory.put(nums[i],i);
            }else{

                return new int[]{memory.get(remainder),i};

            }
        }
        return new int[]{};
    }
}
;
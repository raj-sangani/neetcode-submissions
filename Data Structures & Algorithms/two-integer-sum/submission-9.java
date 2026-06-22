class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> temp = new HashMap<>();
        for(int i=0; i<nums.length; i++){
            temp.put(nums[i], i);
        }
        
        for(int i=0; i<nums.length; i++){
            int diff = target - nums[i];
            if(temp.containsKey(diff) && temp.get(diff)!=i){
                int[] result = {i, temp.get(diff)};
                return result;
            }
           
        }
         return null;
    }
}

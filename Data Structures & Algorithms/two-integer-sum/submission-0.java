class Solution {
    public int[] twoSum(int[] nums, int target) {

    Map<Integer,Integer> myMap= new HashMap<>();
        for(int i =0;i<nums.length;i++)
        {
            if(!myMap.containsKey(target-nums[i]))
            {
                myMap.put(nums[i],i);
            }else {
                int position = myMap.get(target-nums[i]);
                return new int[]{position,i};
            }
        }
        return new int[]{};
         
    }
}

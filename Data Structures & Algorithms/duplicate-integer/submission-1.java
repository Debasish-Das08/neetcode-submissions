class Solution {
    public boolean hasDuplicate(int[] nums) {
//solution is O(n) in time complexity and O(n) in space complexity 
 List<Integer> intList = new ArrayList<>();
        for(int i =0;i<nums.length;i++)
        {
            if(intList.contains(nums[i]))
            {
               
                return true;
            }
            else
            {
                intList.add(nums[i]);
            }
        }
        return false;

 
    }
}

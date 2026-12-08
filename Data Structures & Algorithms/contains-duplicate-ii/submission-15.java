class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        int i=0;
        int j=0;
        Set<Integer> set = new HashSet<>();
        while (j < nums.length) {

            if (set.contains(nums[j])) {
                return true;
                
            }

            set.add(nums[j]);

            if (j - i + 1 < k) {
                j++;
            } else {
                
                if(j+1<nums.length)
                {
                    if(set.contains(nums[j+1])) {
                        return true;
                    }
                }
                set.remove(nums[i]);
                i++;
                j++;
            }
}

        return false;
    }
}

  
    

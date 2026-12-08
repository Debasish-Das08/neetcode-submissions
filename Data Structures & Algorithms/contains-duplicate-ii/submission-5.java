class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        boolean flag = false;
        int i=0;
        int j=0;
        Queue<Integer> queu = new LinkedList<>();
        while(j<nums.length)
        {
            if(queu.contains(nums[j]))
            {
                return true;
            }
            queu.add(nums[j]);
            if(j-i+1<k)
            {
                j++;
            }else {
                if(j+1<nums.length)
                {
                    if(queu.contains(nums[j+1])) {
                        return true;
                    }
                }
                queu.poll();
                i++;
                j++;

            }

        }
        return false;
    }
}

  
    

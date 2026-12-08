class Solution {
    public int longestConsecutive(int[] nums) {

        Set<Integer> targetSet = Arrays.stream(nums).boxed().collect(Collectors.toSet());
            int largest = 0;
            for( Integer n : targetSet)
            {
                int count = 0;
                
                if(!targetSet.contains(n-1))
                {
                    count+=1;
                }
                while(targetSet.contains(n+1))
                {
                    count+=1;
                    n=n+1;
                }
                if(largest<count) {
                    largest = count;
                }
            }

            return largest;
        
    }
}

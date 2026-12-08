class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        List<Integer>[] arrayOfList = new List[nums.length +1];
        int index = 0;
        int[] response = new int[k];
        for(int i=1; i<=nums.length;i++)
        {
            arrayOfList[i] = new ArrayList<>();
        }
        Map<Integer,Integer> myMap = new HashMap<>();
        for(int i = 0;i<nums.length;i++)
        {
           myMap.put(nums[i], myMap.getOrDefault(nums[i],0)+1);
        }
        for(Map.Entry<Integer,Integer> fullMap : myMap.entrySet())
        {
         
            arrayOfList[fullMap.getValue()].add(fullMap.getKey());
        }

        for(int i = arrayOfList.length-1;i>0;i--)
        {

           
            if(!arrayOfList[i].isEmpty())
            {
                for(int l : arrayOfList[i])
                {
                    if (index<k) {
                        response[index] = l;
                        index++;
                    }else
                    {
                       return response;

                    }
                }
            }
        }
        return response;  
    }
}

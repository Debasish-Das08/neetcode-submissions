class Solution {
    public int characterReplacement(String s, int k) {

           if(s.isEmpty() || Objects.isNull(s))
        {
            return 0;
        }  
               String[] arr = s.split("");
        int i =0;
        int j =0;
        int maxFreq = 0;
        int windowSize = 0;
        int maxSize = 0;

        Map<String, Integer> map = new HashMap<>();

        while(j< arr.length)
        {
            map.merge(arr[j],1,Integer::sum);
            windowSize+=1;
            maxFreq = Integer.max(maxFreq,map.get(arr[j]));
            if(windowSize-maxFreq>k)
            {
                map.merge(arr[i],-1,Integer::sum);
                i++;
                windowSize-=1;
            }else {
                maxSize = Integer.max(maxSize, windowSize);
            }
j++;
        }
        return maxSize;
    } 
        
    }


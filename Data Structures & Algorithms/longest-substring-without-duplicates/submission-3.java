class Solution {
    public int lengthOfLongestSubstring(String s) {
        
        char[] words = s.toCharArray();

        int i =0;
        int j =0;
        int count =0;
        int longestSubString = 0;
        Map<Character, Integer> map = new HashMap<>();
        
        while (j<words.length)
        {

        map.merge(words[j],1,Integer::sum);
        
        if((j-i+1)==map.size())
        {
            
            longestSubString = Integer.max(longestSubString,map.size());

        }else
        {
            while((j-i+1)>map.size())
            {
                map.merge(words[i],-1,Integer::sum);
                
                if(map.get(words[i])==0)
                {
                    map.remove(words[i]);
                }
                i++;
            }
        }
    j++;
        }
        return longestSubString;
    }
}

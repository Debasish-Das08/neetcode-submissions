class Solution {
    public boolean checkInclusion(String s1, String s2) {

        int i =0;
        int j =0;
        int count = 0;
        int remaining = s1.length();
        Map<String,Integer> map = new HashMap<>();
        String[] arr = s2.split("");
        Arrays.stream(s1.split("")).forEach(e->map.merge(e,1,Integer::sum));
        while(j<arr.length)
        {
            if(map.containsKey(arr[j]))
            {
                if(map.get(arr[j])>0)
                {
                    remaining --;
                }
                map.merge(arr[j],-1,Integer::sum);
            }
            if(j-i+1<s1.length())
            {
                j++;
            }else
            {
                if(remaining==0)
                {
                    return true;
                }
                if(map.containsKey(arr[i]))
                {
                    if(map.get(arr[i])>=0) {
                        remaining++;

                    }
                    map.merge(arr[i],1,Integer::sum);
                }
                i++;
                j++;
            }

        }
        return false;
}
}


class Solution {
    public boolean isAnagram(String s1, String s2) {

       HashMap<Character, Integer> myHashMap = new HashMap<>();
        if(s1.length()!=s2.length())
        {
            return false;
        }
        for(int i = 0;i<s1.length();i++)
        {
            if(myHashMap.containsKey(s1.charAt(i)))
            {
                myHashMap.put(s1.charAt(i), (myHashMap.get(s1.charAt(i))+1));
            }else
            {
                myHashMap.put(s1.charAt(i),1);
            }
            if(myHashMap.containsKey(s2.charAt(i)))
            {
                myHashMap.put(s2.charAt(i), (myHashMap.get(s2.charAt(i))-1));
            }else
            {
                myHashMap.put(s2.charAt(i),-1);
            }
        }
 for (Integer count : myHashMap.values()) {
            if (count != 0) {
                return false;

            }
        }
                return true;

         

    }
}

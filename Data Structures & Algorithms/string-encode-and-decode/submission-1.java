class Solution {

    public String encode(List<String> strs) {

    String encodedString = "";
    for(String str : strs)
    {
         encodedString = encodedString+(str.length()+"#"+str);

    }
     return encodedString;

    }

    public List<String> decode(String str) {

        int i =0;
        int length;
        List<String> decodedList = new ArrayList<>();
        String subLength;
        while(i < str.length())
        {
             subLength = "";
            while(str.charAt(i)!='#')
            {
                subLength = subLength+str.charAt(i);
               i++;
            }
          length = Integer.parseInt(subLength);
            decodedList.add((str.substring(i+1,i+length+1)));
          i+=length+1;
        }
        return decodedList;
    }
}

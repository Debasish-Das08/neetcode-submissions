class Solution {
   public int maxArea(int[] heights) {

        int width = heights.length-1;
        int i = 0;
        int j = width;
        int max =0;
        
        while(i!=j)
        {
          int current = Math.min(heights[i],heights[j])*width;
System.out.println(current);
          if(heights[i]>heights[j])
          {
            j--;
             
          }else{
               i++;
          }
          if(current>max)
          {
              max = current;
          }
          width--;
        }
        return max;
   }
}

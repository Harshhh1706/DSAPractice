class Solution {
   public int maxArea(int[] height) {
       int n = height.length;
       int maxWater = 0;
       int left = 0, right = n - 1; 

       while (left < right) {
           int width = right - left; 
           int minHeight = Math.min(height[left], height[right]);
           maxWater = Math.max(maxWater, width * minHeight); 
           if (height[left] < height[right])
               left++;
           else
               right--;
       }


       return maxWater;
   }
}
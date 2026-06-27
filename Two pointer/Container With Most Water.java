class Solution {
    public int maxArea(int[] height) {
        int i=0,j=height.length-1,m=0;
        while(i<j){
            int min=Math.min(height[i],height[j]);
            int k=min*(j-i);
            if(m<k){
                m=k;
            }
            if(height[i]>height[j])
            j--;
            else
            i++;
        }
        return m;
    }
}
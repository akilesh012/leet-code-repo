class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int n=arr.length;
        int c=0,sum=0,t=k*threshold;
      for(int i=0;i<n;i++){
        sum+=arr[i];
        if(i<k-1) continue;
     if(i>k-1){
        sum-=arr[i-k];
      }
      if(sum>=t) c++;
    }
      return c;
    }
}
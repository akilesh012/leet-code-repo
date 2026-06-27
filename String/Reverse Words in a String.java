class Solution {
    public String reverseWords(String s) {
        String[] p=s.trim().split("\\s+");
        int i=0,j=p.length-1;
        while(i<j){
            String t=p[i];
            p[i]=p[j];
            p[j]=t;
            i++;
            j--;
        } 
        return String.join(" ",p);
    }
}
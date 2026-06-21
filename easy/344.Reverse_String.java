class Solution {
    public void reverseString(char[] s) {
       //int a=s.length;
       char[] rev=new char[s.length];
       int k=0;
       for(int i=s.length-1;i>=0;i--)
       {
           rev[k++]=s[i];
       } 
       for(int i=0;i<s.length;i++)
       {
        s[i]=rev[i];
       }
    }
}
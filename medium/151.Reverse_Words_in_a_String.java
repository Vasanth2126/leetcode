class Solution {
    public String reverseWords(String s) {
        String[] str=s.trim().split(" ");
        s="";
        for(int i=str.length-1;i>=0;i--)
        {
            s+=str[i];
            if(i!=0)
            {
                s+=" ";
            }
        }
        s=s.trim().replaceAll("\\s+"," ");
        return s;
    }
}
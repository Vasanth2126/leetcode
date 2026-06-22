class Solution {
    public boolean isPalindrome(String s) {
        String a="";
        for(int i=0;i<s.length();i++)
        {
            char c=s.charAt(i);
            if(c>='A' && c<='Z')
            {
                a+=(char)(c+32);
            }
            if(c>='a' && c<='z')
            {
                a+=c;
            }
            if (c>='0' && c<='9')
            {
                a+=c;
            }
        }
        String b="";
        for(int i=a.length()-1;i>=0;i--)
        {
            b+=a.charAt(i);
        }
        return a.equals(b);
    }
}
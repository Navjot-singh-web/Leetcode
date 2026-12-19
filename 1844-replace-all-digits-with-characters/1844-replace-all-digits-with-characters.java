class Solution {
    public String replaceDigits(String s) {
        String a="";
        int n=s.length();
        for(int i=0;i<n;i++){
            if(i%2==0)
               a=a+s.charAt(i);
            else{
                 int x=(int)s.charAt(i-1);
                 x+=s.charAt(i)-'0';
                 a=a+(char)x;
            }
        }
        return a;
    }
}
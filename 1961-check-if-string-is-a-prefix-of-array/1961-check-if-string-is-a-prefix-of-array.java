class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String a="";
        int cnt=0;
        for(String x:words){
            a= a+x;

            if(a.length()>=s.length())
              return a.equals(s);
        }
        return false;
    }
}
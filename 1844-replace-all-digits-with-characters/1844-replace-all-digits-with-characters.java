class Solution {
    public String replaceDigits(String s) {
        String ns="";
        for(int i=1;i<s.length();i=i+2){
            char s1=shift(s.charAt(i-1),s.charAt(i)-'0');
            ns=ns+s.charAt(i-1)+s1;
        }
        if(s.length()%2!=0)
        ns=ns+s.charAt(s.length()-1);
        return ns;
    }
        char shift(char a,int x){
            int c=(int)a+x;
            char ch=(char)c;
            return ch;
        }
}